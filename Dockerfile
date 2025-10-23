FROM eclipse-temurin:17
COPY target/autodeploy.jar autodeploy.jar
CMD ["java","-jar","autodeploy.jar"]
