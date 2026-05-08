# Blockchain Payment Service API

A production-style enterprise backend project built with Java 21 and Spring Boot. This system demonstrates REST API design, JWT authentication, gRPC support, and blockchain integration (Hedera & Solidity).

## 🚀 Tech Stack

* **Java 21**
* **Spring Boot 3.2.x**
* **Spring Security** with JWT (JJWT)
* **Maven** for Dependency Management
* **PostgreSQL** (Database)
* **Redis** (Caching/Messaging)
* **Docker & Docker Compose** (Containerization)
* **OpenAPI/Swagger** (Documentation)
* **gRPC** (High-performance RPC)
* **Solidity** (Smart Contracts)
* **Hedera SDK** (Blockchain Integration)

## 🏗️ Architecture

The project follows a clean enterprise layered architecture:

* `controller/`: REST endpoints and API documentation.
* `service/`: Business logic and service orchestration.
* `repository/`: Data access layer (JPA/Hibernate).
* `entity/`: Database models.
* `dto/`: Data Transfer Objects for API requests/responses.
* `config/`: Application and security configurations.
* `security/`: JWT and authentication logic.
* `grpc/`: gRPC service implementations and proto files.
* `exception/`: Global exception handling.

## 🛠️ Setup & Running

### Prerequisites

* Docker & Docker Compose
* Java 21 (if running locally)
* Maven (if building locally)

### Running with Docker (Recommended)

1. Clone the repository.
2. Run the following command:
   ```bash
   docker compose up --build
   ```
3. The API will be available at `http://localhost:8080`.
4. Swagger UI: `http://localhost:8080/swagger-ui.html`.
5. gRPC Server: `localhost:9090`.

### Running Locally

1. Ensure PostgreSQL is running (or use Docker Compose for the DB).
2. Update `src/main/resources/application.yml` with your credentials.
3. Build the project:
   ```bash
   mvn clean install
   ```
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

## 📝 API Documentation

The project uses SpringDoc OpenAPI for documentation.

* **Auth**: `/api/auth/signup`, `/api/auth/login`
* **Users**: `/api/users/me`, `/api/users` (ADMIN)
* **Transactions**: `/api/transactions` (POST/GET), `/api/transactions/{id}`
* **Hedera**: `/api/hedera/create-account`, `/api/hedera/balance/{id}`

## 🔐 Security

* **JWT Authentication**: Secured endpoints require a `Bearer` token.
* **RBAC**: Role-based access control for `USER` and `ADMIN`.
* **Password Hashing**: BCrypt encryption for user passwords.

## 🔗 Advanced Features

### gRPC Service
A `TransactionVerificationService` is implemented to handle high-performance transaction verification. Proto files are located in `src/main/proto`.

### Blockchain & Smart Contracts
* **Solidity**: A `PaymentLedger.sol` contract is provided for basic balance management and transfers.
* **Hedera**: Integrated with Hedera SDK to create testnet accounts and query balances.

## 🧪 Testing

Run tests using:
```bash
mvn test
```

## 📜 License
This project is licensed under the MIT License.
