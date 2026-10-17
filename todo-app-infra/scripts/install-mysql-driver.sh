#!/usr/bin/env bash
set -euo pipefail
: "${PAYARA_HOME:?Define PAYARA_HOME con la ruta de Payara Server}"
: "${MYSQL_CONNECTOR_JAR:?Define MYSQL_CONNECTOR_JAR apuntando al mysql-connector-j-*.jar}"
cp "$MYSQL_CONNECTOR_JAR" "$PAYARA_HOME/glassfish/domains/domain1/lib/"
# Para una instalación compartida entre dominios, también puede copiarse a $PAYARA_HOME/glassfish/lib/.
echo "Driver instalado. Reinicia Payara antes de crear/probar el pool."
