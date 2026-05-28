FROM eclipse-temurin:21

WORKDIR /app

COPY target/csvConvert_app.jar csvConvert_app.jar

ENTRYPOINT ["java", "-jar", "csvConvert_app.jar"]