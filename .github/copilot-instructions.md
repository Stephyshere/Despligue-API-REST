# Copilot AI Agent Instructions for despliegue-pets

## Project Overview
- This is a Spring Boot REST API for managing pets, with a PHP frontend for displaying pet data.
- Backend: Java 21, Spring Boot 3.5.x, JPA (MySQL/H2), REST endpoints under `/pet`.
- Frontend: PHP (`Frontend/index.php`) fetches pet data from the backend and renders it in a Bootstrap-styled table.

## Architecture & Data Flow
- Main entry: `DesplieguePetsApplication.java` (Spring Boot app)
- Entity: `Entity/pet.java` (JPA entity for pets)
- Repository: `repository/IPetRepository.java` (Spring Data JPA interface)
- Controller: `Controller/ControllerPets.java` (REST endpoints, e.g., `/pet/listadoPets` returns all pets)
- Configuration: `src/main/resources/application.properties` (DB config, JPA settings)
- Frontend: `Frontend/index.php` (calls backend at `http://localhost:3000/listadoPets`)

## Developer Workflows
- **Build:** Use Maven wrapper: `./mvnw clean install` (or `mvnw.cmd clean install` on Windows)
- **Run:** `./mvnw spring-boot:run` (or use IDE run/debug)
- **Test:** `./mvnw test` (JUnit, see `DesplieguePetsApplicationTests.java`)
- **Database:** Uses MySQL by default (see `application.properties`), H2 for dev/testing.
- **API:** Main endpoint: `GET /pet/listadoPets` (returns all pets as JSON)

## Project Conventions & Patterns
- Java package structure: `com.hellin.despliegue_pets.[Controller|Entity|repository]`
- Entity class is lowercase (`pet`), but Java convention is PascalCase (consider for future changes)
- REST endpoints are grouped under `/pet`
- Dependency injection via constructor in controllers
- Use of Spring Data JPA for repository pattern

## Integration Points
- PHP frontend expects backend to run on `localhost:3000` (adjust if backend port changes)
- MySQL connection details in `application.properties` (update for production)
- All data flows from MySQL → Spring Boot API → PHP frontend

## Key Files
- `pom.xml`: Maven dependencies and plugins
- `src/main/resources/application.properties`: DB and JPA config
- `Frontend/index.php`: PHP client for REST API
- `src/main/java/com/hellin/despliegue_pets/Controller/ControllerPets.java`: REST API logic

## Example: Add a New Endpoint
- Add method to `ControllerPets.java` with appropriate `@GetMapping`/`@PostMapping`
- Add method to `IPetRepository.java` if custom DB query is needed
- Update frontend to consume new endpoint if required

---

If any conventions or workflows are unclear, please request clarification or examples from the maintainers.
