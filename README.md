# HelloBoot - Bookmarks API

HelloBoot is a modern Spring Boot application designed to manage Bookmarks. It demonstrates best practices using **Spring Modulith**, **Testcontainers**, **Flyway**, and **Docker Compose** for a seamless developer experience.

## 🚀 Tech Stack
- **Java:** 25
- **Framework:** Spring Boot 4.0.x
- **Architecture:** Spring Modulith (Domain-Driven Design)
- **Database:** PostgreSQL 17
- **Migrations:** Flyway
- **Testing:** JUnit 5, Testcontainers, WebTestClient

---

## 🛠️ Prerequisites
Before you begin, ensure you have the following installed on your machine:
1. **Java 25** (or compatible JDK)
2. **Docker Desktop** (Must be running for database & testing)
3. *No local PostgreSQL installation is required!*

---

## 🏃‍♂️ Runbook: How to Start the Application

There are two ways to run this application locally, depending on your preference.

### Option 1: The Command Line Way (Recommended)
This method uses Spring Boot's built-in Docker Compose support. It will automatically start PostgreSQL, connect to it, and stop it when you shut down the app.

```bash
# Start the application and the database automatically
./mvnw spring-boot:run
```

### Option 2: The IDE Way (IntelliJ, Eclipse, VS Code)
If you prefer clicking the green "Play" button on `HelloBootApplication.java` inside your IDE, you must start the database manually first.

```bash
# 1. Start the database in the background
docker compose up -d

# 2. Click "Run" or "Debug" in your IDE for HelloBootApplication.java
```
*(Note: If you skip step 1, your IDE won't be able to connect to a database and the app will crash).*

---

## 🔌 API Endpoints (Quick Testing)

By default, the application runs on `http://localhost:8080`. You can import these payloads into **Yaak**, **Postman**, or **Insomnia** to test the API.

### 1. Create a Bookmark (POST)
**URL:** `POST http://localhost:8080/api/bookmarks`
**Headers:** `Content-Type: application/json`
**Body:**
```json
{
  "title": "Spring Boot Reference",
  "description": "Learning Spring Boot architecture."
}
```

### 2. Get All Bookmarks (GET)
**URL:** `GET http://localhost:8080/api/bookmarks`

### 3. Update a Bookmark (PUT)
**URL:** `PUT http://localhost:8080/api/bookmarks/1` *(Replace '1' with your ID)*
**Headers:** `Content-Type: application/json`
**Body:**
```json
{
  "title": "Spring Boot Reference - Updated",
  "description": "Updated description."
}
```

### 4. Delete a Bookmark (DELETE)
**URL:** `DELETE http://localhost:8080/api/bookmarks/1` *(Replace '1' with your ID)*

---

## ⚙️ Configuration & Database Internals

### 🏗️ Database Migrations (Flyway)

#### What is Flyway?
Think of Flyway as **Git for your Database**.
- In the old days, developers would manually run SQL scripts on their laptops, then email them to a DBA to run on production. This was slow and error-prone.
- With Flyway, your **Database Schema (Structure)** is part of your code. If you add a column to Java, you *must* add a SQL migration script to the project.

#### How it works locally:
1.  **Detection:** When the app starts, Flyway looks in `src/main/resources/db/migration/`.
2.  **Naming Convention:** Scripts must follow a strict naming rule: `V<Number>__<Description>.sql` (e.g., `V1__create_bookmarks_table.sql`).
3.  **Versioning:** Flyway creates a table in your DB called `flyway_schema_history`. It records every script it has already run.
4.  **Automatic Execution:** If you add a new file `V2__add_tags_to_bookmarks.sql`, Flyway will see that `V2` hasn't been run yet and execute it automatically.

#### 🚀 How to apply migrations to a PRODUCTION database:
In a professional environment (like AWS, Azure, or Heroku), you **never** run SQL manually. Instead, you follow the **"Automated Deployment"** pattern:

1.  **Code Changes:** You add a new feature (e.g., adding a `tags` column to Bookmarks).
2.  **Migration Script:** You create `V2__add_tags_to_bookmarks.sql` in your code.
3.  **Deploy Code:** You push your code to your server.
4.  **Auto-Migrate:** When your application starts up on the production server, it will:
    - Connect to the **Production Database**.
    - Check the `flyway_schema_history` table in production.
    - See that `V2` is missing.
    - **Automatically run the SQL script** on the live production database before the new code starts handling users.
    - *Result:* Your database and your code are always in perfect sync.

### 🏊 Connection Pooling (HikariCP)
Spring Boot automatically uses **HikariCP** to manage database connections efficiently. 
If you want to view or tweak the connection pool sizes, check `src/main/resources/application.properties`:

```properties
# Example HikariCP overrides
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.minimum-idle=5

# To see the actual pool configuration in your startup logs, uncomment this:
# logging.level.com.zaxxer.hikari.HikariConfig=DEBUG
```

---

## 🧪 Comprehensive Testing Guide

Testing in this project is divided into three layers to ensure your code is solid from every angle.

### 1. Integration Testing (Real Database)
**File:** `BookmarkControllerTests.java`
- **Purpose:** To test that the API, Service, and Repository all work together with a **Real PostgreSQL Database**.
- **How it works:** We use **Testcontainers**. It starts a real Docker container for the duration of the test. No local database installation is required.
- **Key Tip:** Use the `BaseIT.java` class for all your integration tests to get the Docker setup for free!

### 2. Modularity Testing (Architecture)
**File:** `ModularityTest.java`
- **Purpose:** To ensure your project structure doesn't become a "Big Ball of Mud."
- **What it checks:**
    - **No Cycles:** Module A shouldn't depend on Module B, while Module B also depends on Module A.
    - **Encapsulation:** It ensures that "Internal" classes (those not in the public API) are not being used by other parts of the app.
- **Run this often:** It's your "Architect-in-a-box."

### 3. Verification Commands
```bash
# Run everything (Recommended)
./mvnw test

# Run only the Bookmark tests
./mvnw test -Dtest=BookmarkControllerTests

# Run only the Architecture check
./mvnw test -Dtest=ModularityTest
```

---

## 🏛️ Spring Modulith: The Modular Monolith

Spring Modulith helps developers build **Modular Monoliths**, providing the simplicity of a single codebase with the structural discipline of microservices.

### 1. Module Structure & Visibility
Every top-level package under `io.fablabs.helloboot` represents a **Business Module**. By default, the root package of a module is its **Public API**, while sub-packages are **Internal**.

| Component | Package | Visibility | Purpose |
| :--- | :--- | :--- | :--- |
| **Module API** | `bookmarks/` | `public` | The primary entry point (e.g., `BookmarksAPI.java`). |
| **Services** | `bookmarks.domain/` | `package-private` | Business logic implementation. |
| **Entities** | `bookmarks.domain/` | `package-private` | JPA Entities (e.g., `BookmarkEntity.java`). |
| **Repositories** | `bookmarks.domain/` | `package-private` | Data access (e.g., `BookmarkRepository.java`). |
| **DTOs/Models** | `bookmarks.domain.models/` | `public` | Shared data structures (exposed via `package-info.java`). |

### 2. Encapsulation Rules
To maintain strict boundaries, follow these rules:
- **Never expose Entities:** JPA Entities must be `package-private`. Other modules should only interact with DTOs or Domain Models.
- **Hide implementation details:** Keep Repositories and Services `package-private` whenever possible. Use a `public` Facade in the module root as the only gateway.
- **Expose via Named Interfaces:** If you need to expose a sub-package (like DTOs), create a `package-info.java` in that package and annotate it with `@NamedInterface("models")`.

### 3. How to Expose a Sub-package
If the `analytics` module needs to use models from the `bookmarks` module:
1.  Place the models in `bookmarks.domain.models`.
2.  Add a `package-info.java` to that directory:
    ```java
    @NamedInterface("models")
    package io.fablabs.helloboot.bookmarks.domain.models;
    import org.springframework.modulith.NamedInterface;
    ```
3.  The `analytics` module can now import these classes, and `ModularityTest` will pass.

### 4. Decoupling with Events
Spring Modulith allows modules to talk to each other using **Events** instead of direct calls. 
- *Example:* Instead of `Orders` calling `Shipping` directly, it publishes an `OrderCreated` event. 
- This keeps modules completely independent and prevents cyclic dependencies.

### 5. Automated Architectural Documentation
Whenever you run `ModularityTest.java`, Spring Modulith generates:
- **Component Diagrams:** Visual maps of module interactions.
- **Application Canvas:** A detailed report of every module, its API, and its dependencies.
- **Location:** `target/spring-modulith-docs/` after running tests.

---

### 🚀 Case Study: Solving Modularity Violations
We recently fixed an **invalid** `analytics` module. Here is the transformation:

**The Problems:**
1.  **Cycle:** `bookmarks` called `analytics` directly, and `analytics` called `bookmarks` back.
2.  **Encapsulation:** `analytics` was importing `BookmarkService` from an internal package (`bookmarks.domain`).

**The Solutions:**
1.  **Events for Decoupling:** We removed the direct call from `bookmarks` to `analytics`. Instead, `BookmarkService` now publishes a `BookmarkEvent`. The `analytics` module listens for this event using `@ApplicationModuleListener`. This broke the dependency from `bookmarks` to `analytics`.
2.  **Respecting Boundaries:** We changed `AnalyticsService` to only use the `BookmarksAPI` facade, which is the official entry point for the `bookmarks` module.
3.  **Exporting Models:** Since `BookmarkEvent` is in a sub-package, we ensured it's part of a `@NamedInterface` in `package-info.java` so other modules can legally import it.

Now, running `./mvnw test -Dtest=ModularityTest` passes with a clean, acyclic architecture!
