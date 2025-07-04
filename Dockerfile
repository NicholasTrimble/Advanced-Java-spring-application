
FROM node:16-alpine as angular-build
WORKDIR /app/ui
COPY ui/package.json ui/package-lock.json ./
RUN npm install
COPY ui .
RUN npm run build -- --prod


FROM maven:3.8.4-openjdk-11 as maven-build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
COPY --from=angular-build /app/ui/dist ./src/main/resources/static
RUN mvn package -DskipTests


FROM openjdk:11-jre-slim
WORKDIR /app
COPY --from=maven-build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]