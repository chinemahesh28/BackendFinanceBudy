# My-Finance-Pal Backend

This is the Spring Boot backend for the My-Finance-Pal application, built with MySQL database.

## Prerequisites
- **Java 21** or higher.
- **MySQL Server** running on `localhost:3306`.
- **Database**: Create a database named `my_finance_db`.

## Configuration
Database settings are located in `src/main/resources/application.properties`.
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/my_finance_db
spring.datasource.username=root
spring.datasource.password=your_password
```

## Running the Application
Use the Maven wrapper to run the application:
```bash
./mvnw spring-boot:run
```

## API Endpoints

### Users
- `POST /api/users/register`: Register a new user.
- `GET /api/users/{username}`: Get user details.

### Accounts
- `POST /api/accounts`: Create a new financial account.
- `GET /api/accounts/user/{userId}`: Get all accounts for a specific user.

### Transactions
- `POST /api/transactions`: Create a new transaction (automatically updates account balance).
- `GET /api/transactions/account/{accountId}`: Get all transactions for an account.

### Categories
- `GET /api/categories`: List all categories.
- `POST /api/categories`: Create a new category.

## Design Patterns Used
- **Controller-Service-Repository**: Standard Spring architecture for separation of concerns.
- **Transactional Logic**: Ensures account balances are updated atomically during transactions.
- **Lombok**: Reduced boilerplate code for entities and services.
