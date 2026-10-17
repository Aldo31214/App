# Tutorial de instalación: TODO App en dos repositorios

Este tutorial corresponde a la versión separada en dos repositorios:

- **`todo-app`**: código fuente Java, Maven, JSF, JPA, CDI y pruebas.
- **`todo-app-infra`**: Docker, Payara, MySQL, esquema SQL y scripts de infraestructura.

El orden de trabajo es: **1) preparar y levantar contenedores, 2) crear/verificar el esquema, 3) configurar el datasource de Payara, 4) configurar y construir la aplicación, 5) desplegar el WAR**.

---

## 0. Requisitos previos

En macOS instala:

- Docker Desktop con Docker Compose v2.
- JDK 17.
- Maven 3.9 o superior.
- Apache NetBeans (opcional, para desarrollo).

Verifica:

```bash
docker --version
docker compose version
java -version
mvn -version
```

## 0.1 Clonar los dos repositorios

Clona ambos repositorios dentro de un mismo directorio padre. Sustituye las URLs por las de tus repositorios de GitHub:

```bash
mkdir -p ~/workspace/todo
cd ~/workspace/todo

git clone <URL_GITHUB_TODO_APP> todo-app
git clone <URL_GITHUB_TODO_APP_INFRA> todo-app-infra
```

La estructura debe quedar así:

```text
~/workspace/todo/
├── todo-app/
│   ├── pom.xml
│   ├── src/
│   └── docs/
└── todo-app-infra/
    ├── docker-compose.yml
    ├── docker/payara/Dockerfile
    ├── db/
    ├── scripts/
    └── docs/TUTORIAL.md
```

**Importante:** por defecto, Docker Compose monta `../todo-app` dentro de Payara como `/workspace`. Si utilizas otra ubicación o nombre para el repositorio de aplicación, ajusta `APP_WORKSPACE_PATH` en `todo-app-infra/.env`.

# FASE 1. Preparar y levantar los contenedores

## 1.1 Crear el archivo de entorno

Entra al repositorio de infraestructura:

```bash
cd ~/workspace/todo/todo-app-infra
cp .env.example .env
```

Edita `.env` y define contraseñas robustas y diferentes para MySQL root, MySQL aplicación y administración Payara. No uses los textos `REPLACE_WITH_...` literalmente y no compartas ni subas `.env` a GitHub.

Variables principales:

| Variable | Propósito | Valor habitual |
|---|---|---|
| `APP_WORKSPACE_PATH` | Ruta al repositorio Java | `../todo-app` |
| `MYSQL_ROOT_PASSWORD` | Contraseña administrativa MySQL | Secreta |
| `MYSQL_DATABASE` | Base de datos | `todo_app` |
| `MYSQL_USER` | Usuario de aplicación MySQL | `todo_user` |
| `MYSQL_PASSWORD` | Contraseña del usuario MySQL | Secreta |
| `MYSQL_LOCAL_PORT` | Puerto MySQL publicado en Mac | `3307` |
| `PAYARA_ADMIN_USER` | Usuario administrador Payara | `admin` |
| `PAYARA_ADMIN_PASSWORD` | Contraseña de administración Payara | Secreta |
| `PAYARA_HTTP_PORT` | HTTP de Payara | `8080` |
| `PAYARA_ADMIN_PORT` | Consola administrativa | `4848` |

`MYSQL_DATABASE` debe permanecer como `todo_app`, porque el esquema SQL incluido crea y selecciona explícitamente esa base de datos. Para evitar problemas con el formato de propiedades de `asadmin`, no utilices el carácter `:` en `MYSQL_PASSWORD`.

## 1.2 Construir la imagen de Payara

```bash
docker compose build
```

El Dockerfile de `docker/payara/Dockerfile`:

1. Utiliza una etapa Maven/JDK 17 para descargar MySQL Connector/J 9.4.0.
2. Utiliza Payara Server 6 con JDK 17 como imagen final.
3. Copia el driver JDBC al directorio `lib` del dominio Payara.

El contexto de construcción es el propio repositorio de infraestructura. No necesita incluir el código fuente Java.

## 1.3 Iniciar los servicios

```bash
docker compose up -d
docker compose ps
```

Servicios:

| Servicio | Contenedor | Función |
|---|---|---|
| `mysql` | `todo-mysql` | Base de datos MySQL 8.4 |
| `payara` | `todo-payara` | Servidor Jakarta EE / Payara 6 |

Espera a que MySQL muestre `healthy`:

```bash
docker compose logs --tail=100 mysql
docker compose logs --tail=100 payara
```

Payara se conecta a MySQL usando el nombre de servicio `mysql` y el puerto interno `3306`. Desde macOS, las herramientas cliente se conectan a `localhost:3307`.

La consola administrativa se publica en `http://localhost:4848` y las aplicaciones web en `http://localhost:8080`.

## 1.4 Comprobar que Payara ve el repositorio Java

La configuración Compose monta el repositorio `todo-app` como solo lectura en `/workspace` dentro del contenedor Payara.

```bash
docker compose exec payara ls -la /workspace
```

Después de compilar la aplicación, también debe existir:

```bash
docker compose exec payara ls -l /workspace/target/todo-app.war
```

Si el WAR aún no existe, continúa con la FASE 4 y vuelve a ejecutar esta comprobación.

# FASE 2. Crear y verificar el esquema de base de datos

## 2.1 Inicialización automática

El archivo `db/schema.sql` de este repositorio se monta en:

```text
/docker-entrypoint-initdb.d/01-schema.sql
```

La imagen oficial de MySQL ejecuta los scripts de ese directorio al inicializar un directorio de datos vacío. El esquema crea:

- Base de datos `todo_app`.
- Tabla `usuarios`.
- Tabla `todos`.
- Clave foránea `todos.usuario_id` hacia `usuarios.id`.
- Índice para usuario y estado.

**Los scripts de inicialización no se vuelven a ejecutar en cada reinicio.** Si el volumen `todo-mysql-data` ya contiene una base inicializada, cambiar `schema.sql` no modifica automáticamente las tablas existentes.

## 2.2 Verificar tablas

Desde `todo-app-infra`:

```bash
docker compose exec mysql sh -c \
'mysql -u"$MYSQL_USER" -p"$MYSQL_PASSWORD" "$MYSQL_DATABASE" -e "SHOW TABLES;"'
```

Resultado esperado:

```text
todos
usuarios
```

## 2.3 Verificar columnas

```bash
docker compose exec mysql sh -c \
'mysql -u"$MYSQL_USER" -p"$MYSQL_PASSWORD" "$MYSQL_DATABASE" -e "DESCRIBE usuarios; DESCRIBE todos;"'
```

Los nombres deben corresponder a los mapeos JPA:

| Entidad Java | Columna SQL |
|---|---|
| `User.passwordHash` | `password_hash` |
| `User.fechaRegistro` | `fecha_registro` |
| `Todo.usuario` | `usuario_id` |
| `Todo.fechaCreacion` | `fecha_creacion` |
| `Todo.fechaAtencion` | `fecha_atencion` |

Las contraseñas de los usuarios finales se almacenan como hash BCrypt, no como texto plano.

## 2.4 Cargar datos semilla (opcional)

`db/seed.sql` no se ejecuta automáticamente. Actualmente contiene una nota para crear el primer usuario desde la pantalla de registro. Para ejecutarlo manualmente:

```bash
docker compose exec -T mysql sh -c \
'mysql -u"$MYSQL_USER" -p"$MYSQL_PASSWORD" "$MYSQL_DATABASE"' < db/seed.sql
```

No es necesario insertar usuarios manualmente: registra el primero desde la aplicación.

## 2.5 Aplicar cambios de esquema posteriormente

No borres el volumen de MySQL para resolver diferencias entre entidades y columnas si deseas conservar datos. Prepara una migración SQL versionada y ejecútala de forma controlada. `docker compose down -v` sí elimina el volumen y todos los datos.

# FASE 3. Configurar el datasource JDBC en Payara

La aplicación JPA utiliza el datasource JTA `jdbc/TodoDS`. Payara lo conecta al pool `TodoPool`, que utiliza el driver MySQL instalado por el Dockerfile.

## 3.1 Crear el pool y el recurso JNDI

Desde la raíz del repositorio `todo-app-infra`:

```bash
./scripts/docker-configure-payara.sh
```

El script:

1. Lee las variables de `.env`.
2. Espera a que Payara acepte comandos administrativos.
3. Crea `TodoPool` si no existe.
4. Prueba el pool con `ping-connection-pool`.
5. Crea `jdbc/TodoDS` si no existe.
6. Elimina el archivo temporal de contraseña al terminar.

El host JDBC es `mysql`, el puerto es `3306` y el nombre de base de datos es `todo_app`.

El script no modifica un pool existente. Si cambias las credenciales MySQL después de haber creado el pool, actualiza sus propiedades desde Payara o recrea el pool de forma controlada.

## 3.2 Verificar datasource

```bash
./scripts/docker-verify.sh
```

También puedes consultar individualmente:

```bash
docker compose exec payara /opt/payara/appserver/bin/asadmin list-jdbc-connection-pools
docker compose exec payara /opt/payara/appserver/bin/asadmin list-jdbc-resources
```

Debe aparecer `TodoPool` y el recurso `jdbc/TodoDS`; el ping del pool debe terminar correctamente.

## 3.3 Consola administrativa Payara

Abre `http://localhost:4848` y verifica:

1. Resources → JDBC → JDBC Connection Pools → `TodoPool` → Ping.
2. Resources → JDBC → JDBC Resources → `jdbc/TodoDS`.

La contraseña administrativa debe coincidir con `PAYARA_ADMIN_PASSWORD` configurada en `.env` y con la configuración real del dominio Payara. No expongas la consola ni el puerto de depuración a redes públicas.

# FASE 4. Configurar, probar y construir la aplicación

Esta fase se realiza en el repositorio **`todo-app`**, no en `todo-app-infra`.

## 4.1 Abrir en NetBeans

1. File → Open Project.
2. Selecciona la carpeta `todo-app`.
3. NetBeans detecta `pom.xml`.
4. Configura JDK 17 como plataforma.
5. No necesitas instalar MySQL ni Payara directamente en macOS: esos servicios se ejecutan en Docker.

## 4.2 Configuración JPA

Archivo:

```text
todo-app/src/main/resources/META-INF/persistence.xml
```

La unidad `todoPU` debe usar transacciones JTA y el datasource:

```xml
<persistence-unit name="todoPU" transaction-type="JTA">
    <jta-data-source>jdbc/TodoDS</jta-data-source>
    <class>com.example.todo.entity.User</class>
    <class>com.example.todo.entity.Todo</class>
</persistence-unit>
```

No agregues usuario, contraseña ni URL JDBC en `persistence.xml`. Payara resuelve el recurso JNDI.

## 4.3 Construcción Maven y pruebas

En una terminal:

```bash
cd ~/workspace/todo/todo-app
mvn clean verify
```

El proyecto utiliza Java 17, Jakarta EE 10, Lombok, SLF4J, BCrypt, JUnit 5, Mockito y JaCoCo.

Resultados esperados:

- Pruebas unitarias ejecutadas correctamente.
- `BUILD SUCCESS`.
- WAR generado en `target/todo-app.war`.
- Reporte JaCoCo en `target/site/jacoco/index.html`.

Si Maven falla por cobertura, revisa el reporte JaCoCo y las reglas configuradas en `pom.xml`.

## 4.4 Conectar NetBeans a MySQL (opcional)

En NetBeans: Window → Services → Databases → New Connection.

| Campo | Valor |
|---|---|
| Host | `localhost` |
| Puerto | `3307` |
| Database | `todo_app` |
| Usuario | `todo_user` |
| Password | valor `MYSQL_PASSWORD` del `.env` de infraestructura |
| JDBC URL | `jdbc:mysql://localhost:3307/todo_app` |

La conexión desde macOS usa `localhost:3307`; Payara usa `mysql:3306`.

## 4.5 Arquitectura de capas

```text
JSF/XHTML -> Controllers CDI -> Services -> Repositories
          -> JPA EntityManager -> jdbc/TodoDS -> TodoPool -> MySQL
```

# FASE 5. Desplegar el WAR en Payara

## 5.1 Confirmar que existe el WAR

```bash
ls -lh ~/workspace/todo/todo-app/target/todo-app.war
```

El volumen configurado en Compose hace que el WAR del repositorio de aplicación esté disponible en el contenedor Payara en:

```text
/workspace/target/todo-app.war
```

## 5.2 Desplegar con el script

Regresa al repositorio de infraestructura:

```bash
cd ~/workspace/todo/todo-app-infra
./scripts/deploy-app.sh
```

El script valida que el WAR exista, utiliza las credenciales administrativas de `.env` mediante un archivo temporal protegido y ejecuta `asadmin deploy --force=true`.

También puedes consultar las aplicaciones desplegadas:

```bash
docker compose exec payara /opt/payara/appserver/bin/asadmin list-applications
```

## 5.3 Probar la aplicación

Abre:

- Aplicación: http://localhost:8080/todo-app/
- Registro: http://localhost:8080/todo-app/register.xhtml
- Consola Payara: http://localhost:4848

Prueba el flujo funcional:

1. Registrar un usuario.
2. Iniciar sesión.
3. Crear una tarea.
4. Editar su descripción.
5. Marcarla como atendida y verificar la fecha.
6. Reabrir la tarea.
7. Eliminar una tarea.
8. Cerrar sesión.
9. Registrar otro usuario y comprobar que no ve las tareas del primero.

# Trabajo diario y comandos frecuentes

## Reconstruir y redesplegar después de cambios Java

```bash
cd ~/workspace/todo/todo-app
mvn clean verify

cd ../todo-app-infra
./scripts/deploy-app.sh
```

No necesitas reconstruir la imagen Docker por cada cambio Java: el WAR se monta desde el repositorio de aplicación.

## Reconstruir Payara después de modificar el Dockerfile

```bash
cd ~/workspace/todo/todo-app-infra
docker compose build --no-cache payara
docker compose up -d --force-recreate payara
./scripts/docker-configure-payara.sh
```

## Comandos de operación

```bash
docker compose ps
docker compose logs -f payara
docker compose logs -f mysql
docker compose restart payara
docker compose stop
docker compose start
docker compose down
```

`docker compose down` elimina contenedores y red, pero conserva el volumen nombrado `todo-mysql-data`.

**Destrucción completa de datos:** `docker compose down -v --remove-orphans` elimina también el volumen MySQL. Sólo ejecútalo si deseas borrar usuarios y tareas y volver a inicializar la base de datos.

# Diagnóstico

| Síntoma | Comprobación |
|---|---|
| Payara no encuentra `/workspace/target/todo-app.war` | Verifica `APP_WORKSPACE_PATH`, la estructura de carpetas hermanas y ejecuta `mvn clean verify`. |
| `NameNotFoundException jdbc/TodoDS` | Ejecuta `./scripts/docker-configure-payara.sh` y verifica `list-jdbc-resources`. |
| `ClassNotFoundException com.mysql.cj.jdbc.MysqlDataSource` | Reconstruye la imagen Payara con `docker compose build --no-cache payara` y recrea el contenedor. |
| `Communications link failure` | En Payara utiliza `mysql:3306`; desde macOS utiliza `localhost:3307`. |
| `Access denied` | Revisa `.env`. Cambiar contraseñas no actualiza las credenciales almacenadas en un volumen ya inicializado ni las propiedades de un pool existente. |
| `Unknown column` | Compara `DESCRIBE usuarios;` y `DESCRIBE todos;` con los `@Column(name=...)` de las entidades. No borres el volumen para corregir un mapeo. |
| El SQL de inicialización no se ejecuta otra vez | Es el comportamiento esperado: los scripts init sólo se ejecutan al inicializar un directorio de datos vacío. Usa migraciones para cambios posteriores. |
| Error de autenticación `asadmin` | Comprueba que `PAYARA_ADMIN_USER` y `PAYARA_ADMIN_PASSWORD` coincidan con el usuario/contraseña reales del dominio Payara. |

# Topología final

```text
macOS
├── todo-app (repositorio Java)
│   ├── Maven / JDK 17
│   └── target/todo-app.war
│
└── todo-app-infra (repositorio de infraestructura)
    ├── docker-compose.yml
    ├── Dockerfile Payara + MySQL Connector/J
    ├── db/schema.sql
    └── scripts/
        ├── docker-configure-payara.sh
        ├── docker-verify.sh
        └── deploy-app.sh

Docker Compose
├── todo-payara
│   ├── /workspace -> montaje de ../todo-app (solo lectura)
│   └── JNDI jdbc/TodoDS -> pool TodoPool
└── todo-mysql:3306
    └── volumen persistente todo-mysql-data

Puertos publicados sólo en loopback:
- localhost:8080 -> Payara HTTP
- localhost:4848 -> Payara Admin
- localhost:8181 -> Payara HTTPS
- localhost:9009 -> depuración (no se habilita JDWP automáticamente)
- localhost:3307 -> MySQL
```
