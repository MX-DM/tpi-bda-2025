# Etapa 1 — Build del microservicio
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copiamos el POM primero para descargar dependencias
COPY pom.xml .
RUN mvn dependency:go-offline

# Copiamos el código y construimos
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2 — Imagen final
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copia el jar generado desde la etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Exponemos el puerto interno
EXPOSE 8080

# Ejecutamos el microservicio
ENTRYPOINT ["java", "-jar",", "app.jar"]
