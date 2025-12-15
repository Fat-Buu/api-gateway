FROM amazoncorretto:25-alpine

WORKDIR /app

COPY target/api-gateway-1.0.0.jar api-gateway-1.0.0.jar

ENTRYPOINT ["java", "-jar", "api-gateway-1.0.0.jar"]

#docker build -t application2-api-gateway:1.0.0 .