package com.ficohsa.salientes.infrastructure.log;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LogTester implements ApplicationRunner {
    
    @Override
    public void run(ApplicationArguments args) {
        // Usa las mismas claves MDC que tu configuración espera
        MDC.put("scheduler", "LOG_TESTER");
        MDC.put("clientId", "FICOHSA");
        MDC.put("executionId", "TEST-123");
        
        log.info("=== INICIANDO PRUEBA DE LOGS ===");
        
        // Test a diferentes archivos
        log.info("[CONSOLE] Este mensaje debe aparecer en consola");
        log.info("[BATCH] Este mensaje debe ir a batch.log");
        log.info("[BUSINESS] Este mensaje debe ir a business.log");
        log.info("[FILE] Este mensaje debe ir a salientes.log");
        
        // Test niveles
        log.trace("TRACE - No debería aparecer si level es INFO");
        log.debug("DEBUG - No debería aparecer si level es INFO");
        log.warn("WARN - Este sí debería aparecer");
        log.error("ERROR - Este sí debería aparecer");
        
        log.info("=== FIN PRUEBA DE LOGS ===");
        
        MDC.clear();
    }
}