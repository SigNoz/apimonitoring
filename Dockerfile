# Use stable Eclipse Temurin 21 JDK (widely used in production)
FROM openjdk:21-jdk

WORKDIR /app

COPY target/api-demo-0.0.1-SNAPSHOT.jar api-demo.jar
COPY opentelemetry-javaagent.jar opentelemetry-javaagent.jar

ENTRYPOINT ["java"]
CMD ["-jar", "api-demo.jar", "--spring.profiles.active=dev"]
