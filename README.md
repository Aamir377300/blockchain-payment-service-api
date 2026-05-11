# Blockchain Payment Service API

Hiero Ledger is a backend API project designed to facilitate payments and ledger management using a hybrid architecture of traditional databases and blockchain technology. The project serves as a technical implementation of a payment gateway that integrates Java-based microservices with the Hedera Hashgraph network and Ethereum-compatible smart contracts.

The primary goal of this project is to demonstrate the integration of enterprise Java frameworks (Spring Boot) with decentralized ledger technologies (DLT) for secure and auditable financial transactions.

---

## 🛠️ Tech Stack

### Backend
- **Java 21**: Core programming language.
- **Spring Boot 3.2.x**: Main framework for API development and dependency injection.
- **Spring Security**: Implementation of JWT-based authentication and authorization.
- **gRPC**: High-performance RPC framework used for transaction verification services.
- **PostgreSQL**: Relational database for storing user data and off-chain transaction metadata.
- **Redis**: Caching layer for session management.

### Blockchain & Smart Contracts
- **Hedera Hashgraph SDK**: Used for interacting with the Hedera network, creating accounts, and querying balances.
- **Solidity**: Language used for writing the `PaymentLedger.sol` smart contract.
- **Hardhat**: Development environment for compiling and testing Solidity contracts.

### Infrastructure
- **Docker & Docker Compose**: Containerization of the API and its dependent services (DB, Redis).
- **Maven**: Build and dependency management tool.

---

## ✨ Features

- **User Authentication**: Secure signup and login system using JWT (JSON Web Tokens) and BCrypt for password encryption.
- **Hybrid Ledger Management**:
    - **Off-chain**: Internal transaction records stored in PostgreSQL for fast retrieval and auditing.
    - **On-chain**: Integration with Hedera Hashgraph for immutable proofs and Solidity smart contracts for balance logic.
- **gRPC Integration**: A dedicated gRPC service for transaction verification, demonstrating low-latency communication between services.
- **API Documentation**: Automated documentation via OpenAPI/Swagger UI, providing a clear interface for testing endpoints.
- **Containerized Environment**: Full setup available via Docker Compose, including the application, database, and caching layers.
- **Role-Based Access Control (RBAC)**: Implementation of `USER` and `ADMIN` roles to restrict access to sensitive management endpoints.

---

## 📂 Project Structure

- `src/main/java`: Backend source code (Controllers, Services, Repositories).
- `src/main/proto`: gRPC definition files.
- `contracts/`: Solidity smart contracts for on-chain logic.
- `docker-compose.yml`: Infrastructure configuration.
- `pom.xml`: Project dependencies and build configuration.
