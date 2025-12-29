#!/bin/bash

set -e

echo "------------------------------------------------"
echo "🚀 Iniciando despliegue de Ordenaris Risk Engine"
echo "------------------------------------------------"

echo "📦 Paso 1: Generando archivo JAR..."
mvn clean package -DskipTests

echo "🐳 Paso 2: Construyendo imagen y levantando servicios..."
docker compose up --build -d

echo "📄 Paso 3: Siguiendo logs de la aplicación (Ctrl+C para salir)..."
echo "------------------------------------------------"
docker compose logs -f risk-engine