FROM openjdk:17

WORKDIR /app
COPY . ${WORKDIR}
RUN ./mvnw package -Dmaven.test.skip
CMD ["sh", "-c", "java -jar ./target/*.jar --debug" ]
