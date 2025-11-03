FROM eclipse-temurin:21-jdk

EXPOSE 8080
COPY target/event-connector-0.0.1.jar myApp.jar
ENTRYPOINT ["java", "-jar", "myApp.jar"]