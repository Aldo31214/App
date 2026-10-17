# TODO App Infraestructura

Repositorio de infraestructura local para **TODO App**: Docker Compose, Payara 6, MySQL 8.4, driver JDBC, esquema SQL y scripts administrativos.

Este repositorio se utiliza junto con el repositorio de código `todo-app`. Ambos deben estar clonados como carpetas hermanas, salvo que se configure `APP_WORKSPACE_PATH` en `.env`.

## Estructura de trabajo esperada

```text
workspace/
├── todo-app/          # Código Java/Maven; genera target/todo-app.war
└── todo-app-infra/    # Este repositorio
```

## Inicio rápido

1. Clona ambos repositorios como carpetas hermanas.
2. Entra a `todo-app-infra`.
3. Crea y edita el archivo de entorno:

   ```bash
   cp .env.example .env
   ```

   Cambia todas las contraseñas de ejemplo. No subas `.env` a GitHub.

4. Construye y levanta la infraestructura:

   ```bash
   docker compose build
   docker compose up -d
   docker compose ps
   ```

5. Comprueba que MySQL esté `healthy`:

   ```bash
   docker compose logs --tail=100 mysql
   ```

6. Verifica las tablas:

   ```bash
   docker compose exec mysql sh -c \
   'mysql -u"$MYSQL_USER" -p"$MYSQL_PASSWORD" "$MYSQL_DATABASE" -e "SHOW TABLES;"'
   ```

7. Configura el datasource JNDI en Payara:

   ```bash
   ./scripts/docker-configure-payara.sh
   ./scripts/docker-verify.sh
   ```

8. En el repositorio `todo-app`, construye y prueba el WAR:

   ```bash
   cd ../todo-app
   mvn clean verify
   ```

9. Regresa a este repositorio y despliega:

   ```bash
   cd ../todo-app-infra
   ./scripts/deploy-app.sh
   ```

URLs locales:
- Aplicación: http://localhost:8080/todo-app/
- Consola Payara: http://localhost:4848
- MySQL desde macOS: `localhost:3307`
- MySQL desde Payara: `mysql:3306`

## Comandos útiles

```bash
docker compose ps
docker compose logs -f payara
docker compose logs -f mysql
docker compose restart payara
docker compose down
docker compose down -v  # ELIMINA también el volumen y los datos MySQL
```

Consulta [`docs/TUTORIAL.md`](docs/TUTORIAL.md) para el procedimiento completo y el orden solicitado: contenedores, esquema, datasource, aplicación y despliegue.
