#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT_DIR"

if [[ ! -f .env ]]; then
  echo "No existe .env. Ejecuta: cp .env.example .env y edita sus contraseñas."
  exit 1
fi

set -a
source .env
set +a

: "${MYSQL_DATABASE:=todo_app}"
: "${MYSQL_USER:=todo_user}"
: "${MYSQL_PASSWORD:?MYSQL_PASSWORD debe estar definido en .env}"
: "${PAYARA_ADMIN_USER:=admin}"
: "${PAYARA_ADMIN_PASSWORD:?PAYARA_ADMIN_PASSWORD debe estar definido en .env}"

ASADMIN=/opt/payara/appserver/bin/asadmin
PASSFILE=/tmp/todo-app-asadmin-pass

# La contraseña viaja por stdin y se escribe en un archivo temporal protegido
# dentro del contenedor; nunca se imprime en la terminal.
printf 'AS_ADMIN_PASSWORD=%s\n' "$PAYARA_ADMIN_PASSWORD" |
  docker compose exec -T payara sh -c 'umask 077; cat > /tmp/todo-app-asadmin-pass'

cleanup() {
  docker compose exec -T payara rm -f "$PASSFILE" >/dev/null 2>&1 || true
}
trap cleanup EXIT

asadmin() {
  docker compose exec -T payara "$ASADMIN" \
    --host localhost \
    --port 4848 \
    --user "$PAYARA_ADMIN_USER" \
    --passwordfile "$PASSFILE" "$@"
}

echo "Esperando a que Payara acepte comandos administrativos..."
ready=false
for _ in $(seq 1 36); do
  if asadmin list-domains >/dev/null 2>&1; then
    ready=true
    break
  fi
  sleep 5
done

if [[ "$ready" != true ]]; then
  echo "Payara no está disponible. Revisa: docker compose logs payara"
  exit 1
fi

if ! asadmin list-jdbc-connection-pools | grep -qE '(^|[[:space:]])TodoPool([[:space:]]|$)'; then
  asadmin create-jdbc-connection-pool \
    --datasourceclassname com.mysql.cj.jdbc.MysqlDataSource \
    --restype javax.sql.DataSource \
    --steadypoolsize 2 \
    --maxpoolsize 20 \
    "--property=serverName=mysql:port=3306:databaseName=${MYSQL_DATABASE}:user=${MYSQL_USER}:password=${MYSQL_PASSWORD}:useSSL=false:allowPublicKeyRetrieval=true:connectionTimeZone=SERVER" \
    TodoPool
else
  echo "TodoPool ya existe; no se modifica."
fi

asadmin ping-connection-pool TodoPool

if ! asadmin list-jdbc-resources | grep -q 'jdbc/TodoDS'; then
  asadmin create-jdbc-resource --connectionpoolid TodoPool --target server jdbc/TodoDS
else
  echo "jdbc/TodoDS ya existe; no se modifica."
fi

echo "Pools JDBC:"
asadmin list-jdbc-connection-pools
echo "Recursos JDBC:"
asadmin list-jdbc-resources
echo "Datasource jdbc/TodoDS configurado."
