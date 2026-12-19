# Movie Ticket Booking Platform

I developed this Java project as a movie-ticket booking platform and evolved it through several service and deployment approaches. The repository contains four independent implementations, each with its own services and Maven projects rather than a single multi-module build.

## Implementations

| Folder | Project version | Overview |
| --- | --- | --- |
| [`Phase I/`](Phase%20I/README.md) | Spring Boot implementation | User, booking, and wallet services with H2 |
| [`Phase 2/`](Phase%202/README.md) | Containerized Spring Boot implementation | Spring Boot services, shared H2 service, and Kubernetes deployment files |
| [`Assignment2_Phase_1/`](Assignment2_Phase_1/README.md) | Akka implementation | Akka booking service alongside Spring Boot user and wallet services |
| [`Assignment2_phase_2/`](Assignment2_phase_2/README.md) | Clustered Akka implementation | Cluster-oriented Akka booking service alongside Spring Boot user and wallet services |

I first implemented the booking, user, and wallet services with Spring Boot, then developed an Akka-based booking service and a cluster-oriented version. The user and wallet services are Spring Boot applications in the Akka implementations.

## Requirements

- Java 17
- Docker and Kubernetes/Minikube for the deployment setup in `Phase 2`
- Python 3 and the `requests` package to run the API test scripts

Each Java service has its own Maven project and Maven wrapper. Build or test a service from its directory, for example:

```sh
cd "Phase I/Booking"
./mvnw test
```

See the README in each project folder for its service layout, build commands, and implementation-specific notes. The Python scripts under `test_Cases` or `testcases` exercise the APIs and expect the corresponding services to be running.
