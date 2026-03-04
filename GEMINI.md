# HelloBoot Project Overview

A Spring Boot 4.x application (`HelloBoot`) developed with Java 25. The project is designed as a modular monolith following Spring Modulith principles, emphasizing domain-driven modularity and clear service boundaries.

## Main Technologies
- **Java:** 25
- **Spring Boot:** 4.0.3 (as per `pom.xml` parent)
- **Database:** PostgreSQL
- **Data Access:** Spring Data JPA
- **Database Migrations:** Flyway
- **Modularity:** Spring Modulith (in-progress/targeted)
- **API Style:** RESTful with Spring WebMVC
- **Validation:** Spring Boot Starter Validation

## Building and Running

### Prerequisites
- Java 25
- Docker (for PostgreSQL via Spring Boot Docker Compose support)

### Key Commands
- **Build the project:** `./mvnw clean compile`
- **Run tests:** `./mvnw test`
- **Run the application:** `./mvnw spring-boot:run`
- **Check code quality:** TODO (Add checkstyle/pmd/spotless)

## Development Conventions

### Package Structure
Organize packages by **business modules**, not by technical layers.
- `io.fablabs.helloboot.shared/`: Cross-cutting concerns (OPEN module).
- `io.fablabs.helloboot.{module}/`: Bounded context for a business module.
  - `config/`: Module-specific configuration.
  - `domain/`: Core business logic (entities, repositories, services, mappers).
  - `rest/`: API layer (controllers, DTOs).
  - `{Module}API.java`: Facade serving as the module's public API.

### Encapsulation Rules
- JPA Entities, Repositories, and Mappers must be **package-private** (non-public) to ensure internal implementation details are hidden within the module.
- Expose functionality only through Service classes or the `{Module}API` facade.

### Naming Conventions
| Type | Convention | Example |
| :--- | :--- | :--- |
| **Entities** | `*Entity` | `BookmarkEntity` |
| **Value Objects** | Domain name (record) | `BookmarkId` |
| **Commands** | `*Cmd` | `CreateBookmarkCmd` |
| **HTTP Request** | `*Request` | `CreateBookmarkRequest` |
| **HTTP Response** | `*Response` | `BookmarkResponse` |
| **Repositories** | `*Repository` | `BookmarkRepository` |
| **Services** | `*Service` | `BookmarkService` |
| **Module API** | `*API` | `BookmarksAPI` |

### Testing Strategy
- **Modularity Tests:** Use `ApplicationModules.verify()` to ensure no cyclic dependencies or encapsulation violations.
- **Integration Tests:** Use `MockMvc` and `@SpringBootTest` for API endpoint verification.
- **Data Access Tests:** Use `@DataJpaTest` with test-specific configurations if needed.
