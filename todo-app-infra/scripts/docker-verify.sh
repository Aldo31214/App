#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT_DIR"

if [[ ! -f .env ]]; then
  echo "ERROR: No existe .env. Crea uno a partir de .env.example."
  exit 1
fi

set -a
source .env
set +a

: "${MYSQL_DATABASE:=todo_app}"
: "${MYSQL_USER:=todo_user}"
: "${MYSQL_PASSWORD:?Falta MYSQL_PASSWORD en .env}"
: "${PAYARA_ADMIN_USER:=admin}"
: "${PAYARA_ADMIN_PASSWORD:?Falta PAYARA_ADMIN_PASSWORD en .env}"

ASADMIN=/opt/payara/appserver/bin/asadmin

asadmin() {
  docker compose exec -T payara sh -c '
    set -eu
    ASADMIN="$1"
    ADMIN_USER="$2"
    ADMIN_PASSWORD="$3"
    shift 3
    PASSFILE=$(mktemp)
    trap "rm -f \"$PASSFILE\"" EXIT
    chmod 600 "$PASSFILE"
    printf "AS_ADMIN_PASSWORD=%s\n" "$ADMIN_PASSWORD" > "$PASSFILE"
    "$ASADMIN" --host localhost --port 4848 \
      --user "$ADMIN_USER" --passwordfile "$PASSFILE" "$@"
  ' sh "$ASADMIN" "$PAYARA_ADMIN_USER" "$PAYARA_ADMIN_PASSWORD" "$@"
}

echo '=== Contenedores ==='
docker compose ps

echo
echo '=== Tablas MySQL ==='
docker compose exec -T mysql sh -c \
  'mysql -u"$MYSQL_USER" -p"$MYSQL_PASSWORD" "$MYSQL_DATABASE" -e "SHOW TABLES;"'

echo
echo '=== Pools JDBC ==='
asadmin list-jdbc-connection-pools

echo
echo '=== Recursos JDBC ==='
asadmin list-jdbc-resources

echo
echo '=== Prueba de conexión JDBC ==='
asadmin ping-connection-pool TodoPool

echo
echo '=== Verificación finalizada ==='
