#!/usr/bin/env bash
set -euo pipefail

: "${PAYARA_HOME:?Define PAYARA_HOME con la ruta de Payara Server}"
: "${DB_USER:=todo_user}"
: "${DB_PASSWORD:?Define DB_PASSWORD mediante una variable de entorno segura}"
: "${DB_HOST:=localhost}"
: "${DB_PORT:=3306}"
: "${DB_NAME:=todo_app}"
: "${PAYARA_DOMAIN:=domain1}"

ASADMIN="$PAYARA_HOME/bin/asadmin"
POOL="TodoPool"
JNDI="jdbc/TodoDS"

echo "== Creando JDBC pool $POOL =="
if "$ASADMIN" list-jdbc-connection-pools | grep -q "^$POOL$"; then
  echo "Pool ya existe: $POOL"
else
  "$ASADMIN" create-jdbc-connection-pool \
    --datasourceclassname com.mysql.cj.jdbc.MysqlDataSource \
    --restype javax.sql.DataSource \
    --steadypoolsize 5 \
    --maxpoolsize 30 \
    --property "serverName=$DB_HOST:port=$DB_PORT:databaseName=$DB_NAME:user=$DB_USER:password=$DB_PASSWORD:useSSL=false:allowPublicKeyRetrieval=true:characterEncoding=UTF-8" \
    "$POOL"
fi

echo "== Creando JDBC resource $JNDI =="
if "$ASADMIN" list-jdbc-resources | grep -q "^$JNDI$"; then
  echo "Resource ya existe: $JNDI"
else
  "$ASADMIN" create-jdbc-resource --connectionpoolid "$POOL" "$JNDI"
fi

echo "== Verificando conexión =="
"$ASADMIN" ping-connection-pool "$POOL"

echo "Datasource listo: java:app/$JNDI"
