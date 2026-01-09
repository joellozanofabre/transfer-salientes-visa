#!/bin/bash
# clean_and_run.sh

echo "🧹 Limpiando directorio de logs..."
rm -rf logs/
rm -rf target/
echo "✅ Limpieza completada"

echo ""
echo "🔧 Compilando proyecto..."
mvn clean compile
echo "✅ Compilación completada"

echo ""
echo "🚀 Ejecutando aplicación..."
export LOG_PATH=./logs
export SPRING_PROFILES_ACTIVE=dev
mvn spring-boot:run