## Configuración de ambientes

Este proyecto usa:
- application.yml (base)
- application-dev.yml
- application-prod.yml

Las credenciales y hosts se inyectan vía variables de entorno.
No deben versionarse secretos.





###cargar variables de entorno
las variables de entorno se cargan con export . Ej export SPRING_PROFILES_ACTIVE=dev
Duran mientras estra prendida la maquina.
Las variables de entorno se leen una vez, al arrancar la JVM

Para cargar varias variables de entorno que viven en un .env usar:

``` sh
set -a
source .env
set +a

./mvnw spring-boot:run
```

mostrar las variables de entorno

``` sh
env

echo $SYBASE_HOST
echo $SPRING_PROFILES_ACTIVE

env | grep SYBASE
env | grep SPRING

```
desde java
```java
System.getenv("SYBASE_HOST");
```

### Parámetros al arrancar
```java
java -jar app.jar --SYBASE_HOST=prod-db
```

### leer la variable de entorno SPRING_PROFILES_ACTIVE para agregarla en log.
```java
String profile = String.join(",", env.getActiveProfiles())
```

## Configuración

- Variables sensibles se definen como variables de entorno
- application.yml contiene configuración común
- application-{profile}.yml define comportamiento por ambiente
- .env solo se usa en desarrollo local


### instalar driver de sybase
mvn install:install-file \
  -Dfile=jconn4-16.0.jar \
  -DgroupId=com.sybase \
  -DartifactId=jconn4 \
  -Dversion=16 \
  -Dpackaging=jar


### Verifica conflictos de dependencias:
```sh
mvn dependency:tree | grep -i log
```

## MDC (Mapped Diagnostic Context) -Trazabilidad
¿Qué es MDC?
MDC significa Mapped Diagnostic Context (Contexto de Diagnóstico Mapeado). Es una característica de los frameworks de logging (SLF4J/Logback/Log4j2) que permite asociar información contextual a todos los mensajes de log generados dentro de un hilo específico.

```java
// Agregar contexto a TODOS los logs de una transacción
MDC.put("scheduler", "SALIENTES_STARTUP");
MDC.put("clientId", "FICOHSA");
MDC.put("executionId", UUID.randomUUID().toString());
```
// Resultado en logs:
// 2026-01-08T08:28:30,389 [SALIENTES_STARTUP] [FICOHSA] [b9dd48e8] INFO .


### Beneficios del MDC:
🔍 Trazabilidad: Seguir una transacción entre microservicios
🎯 Filtrado: Buscar todos los logs de un executionId
📊 Agregación: Contar transacciones por clientId


¿Para qué se usa MDC?
1. Traza de transacciones/distribuidas

// Cada transacción tiene su propio ID
MDC.put("transactionId", UUID.randomUUID().toString());

// Todos los logs relacionados con esta transacción tendrán el mismo ID
// Facilita filtrar logs de una transacción específica

### Ventajas del MDC:
  - Correlación	Agrupa logs relacionados (misma transacción, mismo usuario)
  - Filtrado	Buscar todos los logs de un cliente específico
  - Debugging	Seguir el flujo completo de una operación
  - Auditoría	Traza completa de quién hizo qué y cuándo
  - Monitoreo	Métricas por cliente/transacción

## Que Logramos
### Problemas Resueltos:
✅ Separación de logs por contexto: Batch vs Business vs Errores
✅ Formato estructurado JSON para ELK/Grafana
✅ MDC (Mapped Diagnostic Context) para trazabilidad
✅ Configuración externa mediante variables de entorno
✅ Rotación automática de archivos de log
✅ Eliminación de Logback (default de Spring) por Log4j2


// 1. Logger raíz (captura todo)
com.ficohsa.salientes

// 2. Logger específico para Batch
com.ficohsa.salientes.infrastructure.batch

// 3. Logger específico para Negocio  
com.ficohsa.salientes.application

// 4. Logger para errores (nivel ERROR)
com.ficohsa.salientes (level=ERROR)

## Observabilidad
Logging → ¿Qué pasó? ✅

Metrics → ¿Cuánto? (Prometheus)

Tracing → ¿Dónde? (Jaeger/Zipkin)


### Alertas Inteligentes
# Alertas basadas en patrones:
- Si hay >10 ERROR en 5 minutos → PagerDuty
- Si transaction_duration > 5s → Slack
- Si tasa de éxito < 95% → Email



### Dashboard en Tiempo Real
📊 Dashboard Visa Salientes:
├── Transacciones/minuto: 150
├── Tasa de éxito: 98.7%
├── Errores últimos 24h: 12
├── Cliente con más errores: FICOHSA (8)
└── Batch más lento: visaFileGenerationJob (3.2s)

### Análisis de Rendimiento
-- Consultas ELK para performance:
SELECT clientId, AVG(duration) 
FROM logs 
WHERE logger LIKE '%batch%'
GROUP BY clientId
ORDER BY AVG(duration) DESC

### Debugging Distribuido
🔍 Seguir una transacción end-to-end:
Frontend → API Gateway → Microservicio → Batch → Base de Datos
    ↓         ↓            ↓           ↓         ↓
[executionId: abc123] → [executionId: abc123] → [executionId: abc123]

## Integracion con ELK
Pipeline ELK (Elasticsearch, Logstash, Kibana):

[Archivos JSON] → [Filebeat] → [Logstash] → [Elasticsearch] → [Kibana]
      ↓              ↓            ↓              ↓              ↓
  logs/*.json     Colector     Transforma     Almacena     Visualiza

Niveles de Log:
// CORRECTO - Niveles específicos
log.trace("Detalle interno");    // Debug profundo
log.debug("Valor variable: {}", value); // Desarrollo
log.info("Transacción iniciada");  // Monitoreo operativo
log.warn("Límite casi alcanzado");  // Atención necesaria
log.error("Error crítico", exception); // Intervención requerida

MDC - Contexto por Transacción:
```java
// Inicio de transacción
MDC.put("transactionId", UUID.randomUUID().toString());
MDC.put("userId", "usr123");
MDC.put("operation", "MT103_GENERATION");

try {
    log.info("Iniciando procesamiento");
    // ... lógica ...
    log.info("Procesamiento completado");
} catch (Exception e) {
    log.error("Error en procesamiento", e);
} finally {
    MDC.clear();  // ¡IMPORTANTE!
}
```
Logs Estructurados:
```java
// MEJOR - JSON estructurado
log.info("Procesando transacción", Map.of(
    "transactionId", "txn123",
    "amount", 1500.75,
    "currency", "USD",
    "status", "PROCESSING"
));
```j
// PEOR - String plano
log.info("Procesando transacción txn123 de 1500.75 USD");


### KPIs y Métricas que Puedes Obtener

Desde los Logs:
Disponibilidad: (total - error) / total * 100
Performance: Percentil 95, 99 de duración
Calidad: Tasa de errores por funcionalidad
Uso: Transacciones por cliente/hora
Tendencias: Crecimiento mensual de volúmenes



src/main/java/com/ficohsa/salientes/
├── domain/                          # Núcleo
│   ├── model/
│   │   ├── Transaction.java         # Entidad de dominio
│   │   └── VisaFile.java            # Archivo generado
│   └── ports/
│       ├── input/
│       │   └── TransactionReaderPort.java
│       └── output/
│           └── VisaFileWriterPort.java
├── application/                     # Casos de uso
│   └── services/
│       └── VisaFileService.java
└── infrastructure/
    ├── batch/                       # Configuración Batch
    │   ├── jobs/
    │   │   └── VisaFileGenerationJob.java
    │   ├── quartz/
    │   │   └── VisaJobScheduler.java
    │   ├── listeners/
    │   │   └── VisaJobListener.java
    │   ├── readers/
    │   │   └── JdbcTransactionReader.java
    │   ├── processors/
    │   │   └── VisaTransactionProcessor.java
    │   └── writers/
    │       └── FileVisaWriter.java
    └── adapters/
        └── persistence/
            └── jdbc/
                └── TransactionEntity.java


java -javaagent:opentelemetry-javaagent.jar \
     -Dotel.service.name=$OTEL_SERVICE_NAME \
     -Dotel.traces.exporter=$OTEL_TRACES_EXPORTER \
     -Dotel.metrics.exporter=$OTEL_METRICS_EXPORTER \
     -Dotel.logs.exporter=$OTEL_LOGS_EXPORTER \
     -jar target/salientes-0.0.1-SNAPSHOT.jar \
     --spring.profiles.active=dev                