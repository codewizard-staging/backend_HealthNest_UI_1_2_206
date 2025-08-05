FROM maven:3.5-jdk-8-alpine as build
WORKDIR /app
COPY pom.xml pom.xml
COPY jpa jpa
COPY backend_HealthNest_UI_1_2_206 backend_HealthNest_UI_1_2_206
RUN mvn clean package -DnoTest=true

FROM openjdk:8-jre-alpine
WORKDIR /app
COPY --from=build /app/backend_HealthNest_UI_1_2_206/target/HealthNest_UI_1_2-0.0.1-SNAPSHOT.jar /app
EXPOSE 8080
ENTRYPOINT ["sh", "-c"]
CMD ["java -jar HealthNest_UI_1_2-0.0.1-SNAPSHOT.jar"]