FROM openjdk:17-jdk-alpine

WORKDIR /app


COPY target/jobportal-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your application listens on (if it's a web application)
EXPOSE 8080

# Define the command to run your application when the container starts
CMD ["java", "-jar", "app.jar"]


#in the terminal
# mvn clean install
# docker build -t boss8080/rwandajobportal .docker images
         #to check if docker created
# docker images
#then copy the imagee name and
#docker  docker tag rwanda-jobportal:latest Username/rwanda-jobportal
#docke push Username/rwanda-jobportal