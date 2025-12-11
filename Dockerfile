FROM eclipse-temurin:21.0.5_11-jdk-ubi9-minimal

COPY target/time-converter*.jar time-converter.jar

ENTRYPOINT ["java", "-jar", "/time-converter.jar"]