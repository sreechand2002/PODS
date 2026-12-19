# Spring Boot Implementation

I built this version of the movie-ticket booking platform as three independent Java 17 / Spring Boot services. Each service has its own Maven project, H2 in-memory database configuration, Dockerfile, and test resources.

## Services

| Directory | Responsibility |
| --- | --- |
| `Booking/` | Booking, show, and theatre APIs |
| `User/` | User management |
| `wallet/` | Wallet balances and transactions |
| `test_Cases/` | Python API integration tests |

## Build and run

Build or test each service separately from its directory:

```sh
cd "Phase I/Booking"
./mvnw test
./mvnw spring-boot:run
```

Use the corresponding `User` or `wallet` directory to build or start those services. The included `application.properties` files currently configure each Spring Boot service to use port `8080`; configure distinct ports before running all three locally at the same time.

The Python scripts in `test_Cases/` expect the services to be available at the URLs defined in the scripts. Install Python's `requests` package and start the services with matching ports before running a test, for example:

```sh
python3 test_Cases/test_1.py
```

## Technology

- Java 17 and Spring Boot
- Spring Web and Spring Data JPA
- H2 database
- Maven Wrapper (`mvnw`)
