#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT_DIR"

if [[ ! -f .env ]]; then
  echo "No existe .env. Crea uno a partir de .env.example."
  exit 1
fi

set -a
source .env
set +a

: "${APP_WORKSPACE_PATH:=../todo-app}"
: "${PAYARA_ADMIN_USER:=admin}"
: "${PAYARA_ADMIN_PASSWORD:?PAYARA_ADMIN_PASSWORD debe estar definido en .env}"

APP_DIR="$(cd "$APP_WORKSPACE_PATH" 2>/dev/null && pwd)" || {
  echo "No se encuentra el repositorio de aplicación: $APP_WORKSPACE_PATH"
  exit 1
}
WAR="$APP_DIR/target/todo-app.war"

if [[ ! -f "$WAR" ]]; then
  echo "No existe $WAR. Primero ejecuta 'mvn clean verify' en el repositorio todo-app."
  exit 1
fi

ASADMIN=/opt/payara/appserver/bin/asadmin
PASSFILE=/tmp/todo-app-asadmin-pass

printf 'AS_ADMIN_PASSWORD=%s\n' "$PAYARA_ADMIN_PASSWORD" |
  docker compose exec -T payara sh -c 'umask 077; cat > /tmp/todo-app-asadmin-pass'

cleanup() {
  docker compose exec -T payara rm -f "$PASSFILE" >/dev/null 2>&1 || true
}
trap cleanup EXIT

docker compose exec -T payara "$ASADMIN" \
  --host localhost \
  --port 4848 \
  --user "$PAYARA_ADMIN_USER" \
  --passwordfile "$PASSFILE" \
  deploy --force=true /workspace/target/todo-app.war

echo "Despliegue solicitado. Consulta: docker compose logs --since=5m payara"
