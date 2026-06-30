1. Create a two-stage Dockerfile to build the given Spring Boot application. Then run the container and check if http://localhost:3000/index.html is working well.
    - Stage1: Maven build to create application jar file. Hint: using Maven wrapper (mvnw).
    - Stage2: Run the built jar file.

2. Create a Jenkins pipeline to build and run the Spring Boot application. Deploy using DockerHub.

3. Create a Node Express app with /health endpoint. Start with 3 replicas. Test the app using curl http://localhost:3000/health multiple times and check the hostname.