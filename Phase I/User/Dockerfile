FROM openjdk:17-oracle
WORKDIR /app
COPY . ${WORKDIR}
RUN ./mvnw package
CMD ["sh", "-c", "java -jar ./target/*.jar"]
