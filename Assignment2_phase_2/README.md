# Clustered Akka Booking Service

I extended the Akka-based booking service with cluster-oriented actor functionality. User and wallet are separate Spring Boot services, and each service is an independent Java 17 Maven project.

## Services and resources

| Directory | Responsibility |
| --- | --- |
| `booking_service/` | Akka HTTP booking service, actors, and cluster configuration |
| `user/` | Spring Boot user service |
| `wallet/` | Spring Boot wallet service |
| `testcases/` | Python sequential and concurrent API tests |

The booking module includes Akka Cluster Typed, cluster sharding, and persistence dependencies; its `application.conf` configures cluster settings and a seed node. Review and adjust that local cluster configuration when running outside its expected environment.

## Build and run

Build and test each service independently. For the Akka booking service:

```sh
cd Assignment2_phase_2/booking_service
./mvnw test
./mvnw exec:java
```

Run the Spring Boot services from `user/` and `wallet/` using their Maven wrappers. The Python tests expect the services at `localhost:8080` (user), `localhost:8081` (booking), and `localhost:8082` (wallet); the clustered booking service may require configuration changes for the local runtime.

## Technology

- Java 17
- Akka Typed Actors, Akka HTTP, Cluster Typed, and persistence-related modules
- Spring Boot for user and wallet services
- Maven Wrapper, Docker, and Python API tests
