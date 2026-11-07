Una vez descomprimidos:
Primero: infraestructura
cd $PROY_DIR/todo-app-infra

cp .env.example .env


Edita .env y establece tus contraseñas locales.
Después:
docker compose build
docker compose up -d


Configura Payara:
./scripts/docker-configure-payara.sh
./scripts/docker-verify.sh


Segundo: aplicación Java
cd $PROY_DIR/todo-app

mvn clean verify


Tercero: desplegar
cd $PROY_DIR/todo-app-infra

./scripts/deploy-app.sh


Abre:
http://localhost:8080/todo-app/