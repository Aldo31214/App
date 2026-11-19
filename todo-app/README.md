# TODO App — Jakarta EE 10

Aplicación web multicapa para administrar tareas por usuario. Este repositorio contiene exclusivamente el código fuente y la construcción Maven.

## Stack

- Java 17 y Maven
- Jakarta EE 10 / Payara 6
- JSF, CDI y JPA
- MySQL 8.4 mediante datasource JNDI `jdbc/TodoDS`
- Lombok y SLF4J
- BCrypt
- JUnit 5, Mockito y JaCoCo

## Funcionalidades

- Registro, inicio y cierre de sesión.
- Contraseñas almacenadas como hash BCrypt.
- CRUD de tareas.
- Estados `PENDIENTE` y `ATENDIDA`, con fecha de atención.
- Aislamiento de tareas por usuario autenticado.

## Requisitos

- JDK 17
- Maven 3.9+
- Acceso al repositorio complementario `todo-app-infra` para ejecutar Payara y MySQL con Docker.

## Construir y probar

```bash
mvn clean verify
```

El WAR se genera en `target/todo-app.war`. JaCoCo genera el reporte en `target/site/jacoco/index.html`.

## Ejecutar con Docker

La infraestructura vive en el repositorio separado [todo-app-infra](../todo-app-infra). Clona ambos repositorios en carpetas hermanas:

```text
workspace/
├── todo-app/
└── todo-app-infra/
```

Después sigue `docs/TUTORIAL.md` en `todo-app-infra`. El Compose de infraestructura monta este repositorio en `/workspace` dentro de Payara para desplegar `target/todo-app.war`.

## Configuración JPA

La aplicación espera que Payara tenga configurado el recurso JNDI `jdbc/TodoDS`. No se guardan credenciales JDBC en `persistence.xml`; esas credenciales se administran en el repositorio de infraestructura.

## Seguridad

No agregues contraseñas, archivos `.env`, credenciales locales ni artefactos generados al repositorio. Usa los valores locales definidos en el `.env` del repositorio de infraestructura.


## Pipeline CI/CD

El `Jenkinsfile` de la raíz define el pipeline. Jenkins obtiene este repositorio
desde GitHub, ejecuta Maven (`clean verify`), publica pruebas, ejecuta Semgrep
SAST y, en `main`, analiza con SonarQube y despliega el WAR en Payara. La
configuración de Jenkins y SonarQube está documentada en
`todo-app-infra/docs/CI-CD.md`.

## Internacionalización (i18n)

La aplicación incluye interfaz en español (predeterminado), inglés y francés. La configuración y los pasos para añadir idiomas se documentan en [`docs/INTERNACIONALIZACION.md`](docs/INTERNACIONALIZACION.md). Los bundles están en `src/main/resources/com/example/todo/i18n/` y el selector de idioma está disponible en login, registro y tareas.
