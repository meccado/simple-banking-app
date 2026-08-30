# Simple Banking App

A beginner-friendly Spring Boot REST API for basic banking operations: open an account, check balance, deposit, and withdraw. Data is stored in an in-memory H2 database (resets every time the app restarts).

## Project structure

```
src/main/java/com/example/simplebankingapp/
  controller/   REST endpoints
  dto/          Request/response objects
  exception/    Custom exceptions + global error handler
  model/        JPA entity (Account)
  repository/   Spring Data JPA repository
  service/      Business logic
```

## Run it

```
mvn spring-boot:run
```

The app starts on `http://localhost:8080`. You can browse the H2 database at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:bankingdb`, user: `sa`, no password).

## API

### Open an account
```
POST /api/accounts
Content-Type: application/json

{ "accountHolderName": "Jane Doe", "initialBalance": 100.00 }
```

### Check balance
```
GET /api/accounts/{id}/balance
```

### Deposit
```
POST /api/accounts/{id}/deposit
Content-Type: application/json

{ "amount": 50.00 }
```

### Withdraw
```
POST /api/accounts/{id}/withdraw
Content-Type: application/json

{ "amount": 30.00 }
```

Returns `404` if the account doesn't exist, and `400` if you try to withdraw more than the balance or send an invalid amount.
