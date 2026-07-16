# Usa un'immagine Maven per compilare il progetto
FROM maven:3-eclipse-temurin-23 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Usa un'immagine JRE leggera per eseguire l'applicazione
FROM eclipse-temurin:23-jre-alpine
WORKDIR /app
# Copia il file jar generato nello stadio precedente
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]