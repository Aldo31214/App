# Arquitectura de infraestructura

## Responsabilidades por repositorio

- `todo-app`: código fuente, Maven, entidades, servicios, controladores, vistas y pruebas.
- `todo-app-infra`: imágenes, contenedores, esquema de base de datos, datasource y scripts de operación.

## Topología

```text
macOS
├── todo-app (Maven) -> target/todo-app.war
└── todo-app-infra (Docker Compose)
    ├── todo-payara -> /workspace (bind mount de ../todo-app)
    │   └── JNDI jdbc/TodoDS -> TodoPool
    └── todo-mysql:3306 -> volumen todo-mysql-data
```

Payara resuelve MySQL mediante el DNS interno de Compose `mysql:3306`. Las herramientas ejecutadas en macOS usan `localhost:3307`.

## Persistencia

Los datos de MySQL se almacenan en el volumen nombrado `todo-mysql-data`. `docker compose down` lo conserva; `docker compose down -v` lo elimina.

## Seguridad

- `.env` no se versiona.
- `.env.example` sólo contiene marcadores para secretos.
- Los puertos se publican en `127.0.0.1`.
- Los scripts administrativos crean archivos temporales de contraseña con permisos restrictivos y los eliminan al finalizar.
