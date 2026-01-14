# Etapa 1: build con Maven y JDK 21
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copiar pom.xml y descargar dependencias
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiar código fuente y compilar
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: imagen final con JRE 21
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copiar el jar generado desde la etapa build
COPY --from=build /app/target/pricing-*.jar app.jar

# Exponer el puerto configurado en application.yml
EXPOSE 9090

# Variable de entorno para perfiles (por defecto prod)
ENV SPRING_PROFILES_ACTIVE=prod

# Comando de arranque
ENTRYPOINT ["java","-jar","app.jar"]
