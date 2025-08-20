FROM openjdk:17

EXPOSE 5500

COPY target/MoneyTransferService-0.0.1-SNAPSHOT.jar myapp.jar

CMD ["java", "-jar", "myapp.jar"]