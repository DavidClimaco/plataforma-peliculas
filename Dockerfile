##Etapa 1: Build con Maven y JDK 21
#FROM gradle:8.14.2-jdk21 AS BUILD
#COPY --chown=gradle:gradle . /app
#WORKDIR /app
#RUN gradle bootJar --no-daemon
#
##Etapa 2: Runtime con JDK21
#FROM eclipse-temurin:21-jdk
#WORKDIR /app
#COPY --from=build /app/build/libs/*.jar plataforma_peliculas.jar
#EXPOSE 8080
#ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "plataforma-peliculas-0.0.1-SNAPSHOT.jar"]

# Etapa 1: Build con Maven y JDK 21
FROM maven:3.9.9-eclipse-temurin-21 AS build
COPY --chown=pom.xml . /app
WORKDIR /app
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn package -DskipTests --no-transfer-progress

# Etapa 2: Runtime con JDK 21
FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY --from=build /app/target/*.jar plataforma-peliculas-0.0.1-SNAPSHOT.jar
COPY src/main/resources/application.yaml ./application.yaml
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "plataforma-peliculas-0.0.1-SNAPSHOT.jar"]