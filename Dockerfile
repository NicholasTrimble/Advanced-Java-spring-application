# Stage 1: Build Angular Frontend
FROM node:18 AS frontend-build
WORKDIR /app
COPY src/main/UI/package*.json ./
RUN npm install
COPY src/main/UI/ ./
RUN npx ng build --output-path=dist

# Stage 2: Build Java Backend
FROM maven:3.9.4-eclipse-temurin-17 AS backend-build
WORKDIR /app
COPY pom.xml .
COPY src/main ./src/main
COPY --from=frontend-build /app/dist /app/src/main/resources/static
RUN mvn clean package -DskipTests

# Stage 3: Run the application
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY --from=backend-build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]