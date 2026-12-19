# Containerized Spring Boot Implementation

I extended the Spring Boot booking system with a containerized deployment setup. The user, wallet, and booking services are separate Java 17 Maven projects, with a separate H2 database container and Kubernetes manifests.

## Components

| Directory | Responsibility |
| --- | --- |
| `User/` | Spring Boot user service |
| `wallet/` | Spring Boot wallet service |
| `book-service/` | Spring Boot booking service |
| `H2DB/` | H2 database container and Kubernetes resources |
| `Test_Cases/` | Python API integration tests |
| `launch.sh` | Minikube/Docker/Kubernetes deployment script |

## Build and test

Build or test a Java service from its directory using the Maven Wrapper:

```sh
cd "Phase 2/book-service"
./mvnw test
```

Use the `User/` and `wallet/` directories for the other services. The integration scripts under `Test_Cases/` call local service endpoints and require the services to be running.

## Deployment

The deployment resources are intended for a local Docker and Minikube/Kubernetes environment. The `launch.sh` script describes the image-build, `kubectl apply`, and port-forward workflow; inspect its paths and local prerequisites before running it. The manifests include the H2 database, user, wallet, and booking services.

## Technology

- Java 17 and Spring Boot
- Spring Web and Spring Data JPA
- H2
- Docker and Kubernetes/Minikube
