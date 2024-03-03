FROM eclipse-temurin:17

COPY pom.xml  /pom.xml
COPY src      /src
COPY target   /target
COPY shows.csv.txt /shows.csv.txt
COPY theatres.csv.txt /theatres.csv.txt

RUN apt-get update

RUN apt-get -y install maven

RUN mvn -Dmaven.test.skip=true package

RUN mv /target/*.jar /target/app.jar

CMD ["sh", "-c", "java -jar ./target/*.jar --debug"]

