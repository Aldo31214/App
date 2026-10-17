FROM maven:3.9.9-eclipse-temurin-17 AS jdbc-driver
ARG MYSQL_CONNECTOR_VERSION=9.4.0
RUN mvn -B -q dependency:get -Dartifact=com.mysql:mysql-connector-j:${MYSQL_CONNECTOR_VERSION}

FROM payara/server-full:6.2025.11-jdk17
USER root
ARG MYSQL_CONNECTOR_VERSION=9.4.0
COPY --from=jdbc-driver /root/.m2/repository/com/mysql/mysql-connector-j/${MYSQL_CONNECTOR_VERSION}/mysql-connector-j-${MYSQL_CONNECTOR_VERSION}.jar /opt/payara/appserver/glassfish/domains/domain1/lib/mysql-connector-j.jar
RUN chown payara:payara /opt/payara/appserver/glassfish/domains/domain1/lib/mysql-connector-j.jar
USER payara
EXPOSE 8080 8181 4848 9009
