# Arquitectura de TODO App

## Responsabilidades de los repositorios

- `todo-app`: presentación JSF/XHTML, controladores CDI, servicios, repositorios, entidades JPA y pruebas Maven.
- `todo-app-infra`: Payara, MySQL, Docker Compose, driver JDBC, esquema SQL y scripts de operación.

## Capas de la aplicación

- Presentación: JSF/XHTML y controladores CDI.
- Aplicación: servicios de autenticación y tareas.
- Persistencia: repositorios CDI, EntityManager JPA y unidad `todoPU`.
- Seguridad: sesión HTTP y hash BCrypt.
- Pruebas: JUnit 5, Mockito y JaCoCo.

## Flujo

```text
Browser -> JSF -> CDI Controllers -> Services -> Repositories
        -> JPA EntityManager (todoPU) -> JNDI jdbc/TodoDS
        -> Payara JDBC Pool TodoPool -> MySQL 8.4 / todo_app
```

## Topología de ejecución

```text
workspace/
├── todo-app/             # Este repositorio: Maven y código fuente
│   └── target/todo-app.war
└── todo-app-infra/       # Repositorio Docker/DB/Payara
    ├── docker-compose.yml
    ├── docker/payara/Dockerfile
    ├── db/schema.sql
    └── scripts/
```

Docker Compose monta `../todo-app` como `/workspace` de Payara. El WAR generado por Maven queda visible en `/workspace/target/todo-app.war` y se despliega con el script `deploy-app.sh` del repositorio de infraestructura.

Payara usa el hostname `mysql` y el puerto interno `3306`. Herramientas ejecutadas en macOS usan `localhost:3307`.

## Aislamiento multiusuario

Las operaciones de TODO usan el identificador del usuario autenticado. Los repositorios consultan por `todoId` y `userId` para evitar acceso cruzado entre cuentas.

## Credenciales y transacciones

La tabla `usuarios` guarda el hash BCrypt, no la contraseña original. La unidad `todoPU` usa transacciones JTA administradas por Payara y referencia `jdbc/TodoDS`; `persistence.xml` no contiene credenciales JDBC.



##########
## ====== Reset environment ======

docker compose down -v --remove-orphans

- Reconstruir la imagen de Payara
docker compose build --no-cache

