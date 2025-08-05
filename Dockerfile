# Start with a base image containing Java runtime
FROM openjdk:17

# Make port 8080 available to the world outside this container
EXPOSE 8082

ADD target/ddocker-jenkins-integration.jar docker-jenkins-integration.jar

# Run the jar file 
ENTRYPOINT ["java","-jar","docker-jenkins-integration.jar"]