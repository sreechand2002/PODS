# Akka Booking Service

I developed this version with a Java Akka HTTP / Typed Actors booking service and Spring Boot user and wallet services. The three services are independent applications rather than a single Maven reactor build.

## Services and resources

| Directory | Responsibility |
| --- | --- |
| `booking_service_akka/` | Akka HTTP booking, show, and theatre routes and typed actors |
| `User/` | Spring Boot user service |
| `wallet/` | Spring Boot wallet service |
| `dockerFiles/` | Dockerfiles for the services |
| `test_Cases/` | Python API integration tests |

## Build and run

Build and test each service from its own directory. For the Akka booking service:

```sh
cd Assignment2_Phase_1/booking_service_akka
./mvnw test
```

The booking service's Maven configuration uses `booking.QuickstartApp` as the executable main class:

```sh
./mvnw exec:java
```

Build or run the Spring Boot applications from `User/` and `wallet/` with their Maven wrappers. Start all required services before running an integration test. The tests expect services at `localhost:8080` (user), `localhost:8081` (booking), and `localhost:8082` (wallet).

## Technology

- Java 17
- Akka Typed Actors and Akka HTTP
- Spring Boot for user and wallet services
- Maven Wrapper and Docker
