# Java API Mock Testing Suite

This project provides a robust API testing layer using **Spring Boot 4.0** and **MockMvc**. It simulates a backend environment to validate Authentication and Order management workflows without requiring a live database.

## 📋 Features

- **Mocked Responses**: Uses Spring's `MockMvc` to simulate server responses.
- **Validation Testing**: Validates request bodies (e.g., negative tests for quantity <= 0).
- **Comprehensive Coverage**:
  - `POST /auth/login` (JWT Token generation)
  - `POST /orders` (Order creation)
  - `GET /orders/{id}` (Retrieval)
  - `PUT/PATCH` (Update logic)

## ⚙️ Prerequisites

- **Java JDK 21**
- **Maven 3.x**

## 🚀 Getting Started

1. **Navigate to the directory**:

   ```bash
   cd mockapi
   ```

2. **Compile the project**:

   ```bash
   mvn clean compile
   ```

3. **Run the tests**:
   ```bash
   mvn test
   ```

🧪 **_Test Scenarios Included_**
| Endpoint | Test Type | Scenario |
|:-------------|:---------:|:--------------------------------------------:|
|/auth/login | Positive | Returns mock_jwt_token with 200 OK |
|/auth/login | Negative | Returns 401 Unauthorized for invalid creds |
|/orders | Positive | Successfully creates order with 201 Created |
|/orders | Negative | Validates missing userId or invalid quantity |
|/orders/{id} | Negative | Returns 404 for non-existent Order IDs |
