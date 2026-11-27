FROM amazoncorretto:25-jdk

WORKDIR /app

COPY build/libs/mms-app.jar mms.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/mms.jar"]
