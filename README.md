# SampleWebProject

A Spring Boot REST API project for managing products, backed by Spring Data JPA and an in-memory H2 database.

## Tech Stack

- **Java**: 21
- **Framework**: Spring Boot 4.1.1
- **Web**: Spring Web (`spring-boot-starter-web`)
- **Persistence**: Spring Data JPA (`spring-boot-starter-data-jpa`)
- **Database**: H2 In-Memory Database (`com.h2database:h2`) + H2 Console (`spring-boot-h2console`)
- **Utilities**: Lombok (`1.18.46`), Spring Boot DevTools
- **Build Tool**: Maven (Maven Wrapper included)

## Project Structure

```text
SampleWebProject/
├── src/
│   ├── main/
│   │   ├── java/com/example/SampleWebProject/
│   │   │   ├── SampleWebProjectApplication.java   # Application entry point
│   │   │   ├── Controller/
│   │   │   │   ├── HomeController.java            # Basic greeting & about endpoints
│   │   │   │   ├── LoginController.java           # Placeholder controller
│   │   │   │   └── ProductController.java         # Product CRUD REST endpoints
│   │   │   ├── Services/
│   │   │   │   └── ProductService.java            # Business logic layer
│   │   │   ├── Repository/
│   │   │   │   └── ProductRepo.java               # Spring Data JPA repository
│   │   │   └── View/
│   │   │       └── Products.java                  # JPA Entity model
│   │   └── resources/
│   │       └── application.properties             # App & H2 database configuration
│   └── test/
│       └── java/com/example/SampleWebProject/
│           └── SampleWebProjectApplicationTests.java
├── mvnw / mvnw.cmd                                # Maven Wrapper scripts
└── pom.xml                                        # Maven dependencies & build config
```

## Prerequisites

- **JDK 21** or higher installed and configured (`JAVA_HOME` set).
- No separate Maven installation is required; the included Maven Wrapper (`mvnw` / `mvnw.cmd`) handles building and running the project.

## Getting Started

### 1. Clone the repository

```bash
git clone <your-repository-url>
cd SampleWebProject
```

### 2. Run the application

On **Windows (PowerShell / CMD)**:
```powershell
.\mvnw.cmd spring-boot:run
```

On **macOS / Linux**:
```bash
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080` by default.

### 3. Run tests

On **Windows**:
```powershell
.\mvnw.cmd test
```

On **macOS / Linux**:
```bash
./mvnw test
```

### 4. Build a JAR

```bash
./mvnw clean package
```

## API Endpoints

### General (`HomeController`)

| Method | Endpoint | Description | Response |
| :--- | :--- | :--- | :--- |
| `GET` | `/` | Welcome message | `"welcome Ben10"` |
| `GET` | `/about` | About message | `"learing"` |

### Products (`ProductController`)

| Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| `GET` | `/products` | Get all products | — |
| `GET` | `/products/{PrdId}` | Get a product by ID (returns an empty `Products` object if not found) | — |
| `POST` | `/products` | Add a new product | JSON `Products` object |
| `PUT` | `/products` | Update an existing product | JSON `Products` object |
| `DELETE` | `/products/{PrdId}` | Delete a product by ID | — |

#### `Products` Entity Fields

| Field | Type | Notes |
| :--- | :--- | :--- |
| `PrdId` | `int` | Primary key (`@Id`) |
| `PrdName` | `String` | Product name |
| `Price` | `int` | Product price |

#### Example Requests (`curl`)

**Create a product:**
```bash
curl -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d '{"prdId": 101, "prdName": "Phone", "price": 50000}'
```

**Get all products:**
```bash
curl http://localhost:8080/products
```

**Get product by ID:**
```bash
curl http://localhost:8080/products/101
```

**Update a product:**
```bash
curl -X PUT http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d '{"prdId": 101, "prdName": "Phone Pro", "price": 60000}'
```

**Delete a product:**
```bash
curl -X DELETE http://localhost:8080/products/101
```

## H2 Database & Console

This project uses an in-memory H2 database (`jdbc:h2:mem:testdb`), so data is reset every time the application restarts.

Once the application is running, you can inspect the database in your browser via the H2 Console:

- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **User Name**: `varma`
- **Password**: `varma`

## Configuration

Application settings are defined in `src/main/resources/application.properties`:

```properties
spring.application.name=SampleWebProject
#server.port="8090"
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=varma
spring.datasource.password=varma
```
