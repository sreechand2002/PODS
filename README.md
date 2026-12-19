# Movie Ticket Booking Platform

I built this Java backend project to explore a movie-ticket booking system through several service architectures. It includes user, wallet, and booking services, with Spring Boot and Akka implementations of the booking service, plus a containerized Kubernetes deployment variant.

## What it does

- Organizes user, wallet, and booking functionality into independent services.
- Provides APIs for users, theatres, shows, wallets, and bookings.
- Includes Python integration-test scripts for exercising service workflows.
- Compares a Spring Boot booking service with Akka Typed Actors and Akka HTTP implementations.
- Includes Docker and Kubernetes resources for a local deployment in one implementation.

## Implementations

| Folder | Overview |
| --- | --- |
| [`Phase I/`](Phase%20I/README.md) | Initial Spring Boot user, booking, and wallet services using H2 |
| [`Phase 2/`](Phase%202/README.md) | Containerized Spring Boot services, shared H2 service, and Kubernetes manifests |
| [`Assignment2_Phase_1/`](Assignment2_Phase_1/README.md) | Akka booking service with Spring Boot user and wallet services |
| [`Assignment2_phase_2/`](Assignment2_phase_2/README.md) | Cluster-oriented Akka booking service with Spring Boot user and wallet services |

These are independent project snapshots, not a single Maven multi-module build. The folder names are retained from the original project organization.

## Technology

- Java 17
- Spring Boot, Spring Web, and Spring Data JPA
- Akka Typed Actors and Akka HTTP
- H2
- Maven Wrapper
- Docker, Kubernetes, and Minikube for the deployment variant
- Python `requests` for API integration tests

## Build and test

Each Java service has its own Maven project and wrapper. Run commands from the service directory. For example, to test and run the initial Spring Boot booking service:

```sh
cd "Phase I/Booking"
./mvnw test
./mvnw spring-boot:run
```

For an Akka booking service, use its Maven project:

```sh
cd Assignment2_Phase_1/booking_service_akka
./mvnw test
./mvnw exec:java
```

For other services, enter their respective directories and run `./mvnw test` or `./mvnw spring-boot:run`. On Windows, use `mvnw.cmd`.

The Python scripts are integration tests, so start the required services first and install the test dependency:

```sh
python3 -m pip install requests
python3 "Phase I/test_Cases/test_1.py"
```

The test scripts define their expected local service URLs. Some implementations use the same default port for multiple Spring Boot services, so configure distinct ports before running those services together.

## Deployment

`Phase 2/` contains Dockerfiles, Kubernetes manifests, an H2 database container, and a Minikube launch script. It requires Docker, Minikube, and `kubectl`. Review the script's local paths and prerequisites before running it.

## License

This project is licensed under the [MIT License](LICENSE). Third-party libraries and any externally supplied starter materials remain subject to their own licenses and terms.
