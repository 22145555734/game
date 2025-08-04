FROM openjdk:17-jdk-alpine

ADD target/welcomegame2025-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 16600
ENTRYPOINT java -jar app.jar