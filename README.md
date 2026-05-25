# Customer Service Microservice

Enterprise-grade Customer Management Microservice built with Quarkus, featuring RESTful APIs, PostgreSQL integration, and comprehensive validation.

## 📋 Prerequisites

- Java 25 or later
- Maven 3.8.1+
- Docker & Docker Compose
- PostgreSQL 14+ (or use Docker)

## 🚀 Quick Start

### 1. Database Setup

```bash
# Option 1: Using Docker Compose
docker-compose up -d postgres

# Option 2: Manual PostgreSQL setup
createdb customer_db
```

### 2. Build the Project

```bash
mvn clean package
```

### 3. Run in Development Mode

```bash
mvn quarkus:dev
```

The application will start on `http://localhost:8080`

### 4. Access Swagger UI

```
http://localhost:8080/q/swagger-ui
```

## 🔧 Configuration

Edit `src/main/resources/application.properties`:

```properties
quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5432/customer_db
quarkus.datasource.username=postgres
quarkus.datasource.password=postgres
```

## 📦 Build & Deploy

### Build JAR

```bash
mvn clean package -DskipTests
```

### Build Docker Image

```bash
docker build -t customer-service:1.0.0 .
```

### Run Docker Container

```bash
docker run -e DB_URL=jdbc:postgresql://postgres:5432/customer_db \
           -e DB_USER=postgres \
           -e DB_PASSWORD=postgres \
           -p 8080:8080 \
           customer-service:1.0.0
```

### Native Build (GraalVM)

```bash
mvn clean package -Dnative -DskipTests
```

## 🔌 API Endpoints

### Base URL
```
http://localhost:8080/api/v1/customers
```

### Endpoints

#### 1. Create Customer
```bash
POST /api/v1/customers
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "+1234567890",
  "address": "123 Main Street"
}
```

**Response (201):**
```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "phone": "+1234567890",
    "address": "123 Main Street",
    "isActive": true,
    "createdAt": "2025-01-20T10:30:00",
    "updatedAt": "2025-01-20T10:30:00"
  },
  "code": "CREATED"
}
```

#### 2. Get Customer by ID
```bash
GET /api/v1/customers/{id}
```

**Response (200):**
```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "phone": "+1234567890",
    "address": "123 Main Street",
    "isActive": true,
    "createdAt": "2025-01-20T10:30:00",
    "updatedAt": "2025-01-20T10:30:00"
  }
}
```

#### 3. Get All Customers
```bash
GET /api/v1/customers
```

**Response (200):**
```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john@example.com",
      "phone": "+1234567890",
      "address": "123 Main Street",
      "isActive": true,
      "createdAt": "2025-01-20T10:30:00",
      "updatedAt": "2025-01-20T10:30:00"
    }
  ]
}
```

#### 4. Update Customer
```bash
PUT /api/v1/customers/{id}
Content-Type: application/json

{
  "name": "Jane Doe",
  "email": "jane@example.com",
  "phone": "+9876543210",
  "address": "456 Oak Avenue"
}
```

**Response (200):**
```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": {
    "id": 1,
    "name": "Jane Doe",
    "email": "jane@example.com",
    "phone": "+9876543210",
    "address": "456 Oak Avenue",
    "isActive": true,
    "createdAt": "2025-01-20T10:30:00",
    "updatedAt": "2025-01-20T10:35:00"
  }
}
```

#### 5. Delete Customer
```bash
DELETE /api/v1/customers/{id}
```

**Response (204):** No Content

#### 6. Search by Email
```bash
GET /api/v1/customers/search/email?email=john@example.com
```

**Response (200):**
```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "phone": "+1234567890",
    "address": "123 Main Street",
    "isActive": true,
    "createdAt": "2025-01-20T10:30:00",
    "updatedAt": "2025-01-20T10:30:00"
  }
}
```

#### 7. Search by Name
```bash
GET /api/v1/customers/search/name?name=John
```

**Response (200):**
```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john@example.com",
      "phone": "+1234567890",
      "address": "123 Main Street",
      "isActive": true,
      "createdAt": "2025-01-20T10:30:00",
      "updatedAt": "2025-01-20T10:30:00"
    }
  ]
}
```

#### 8. Get Total Count
```bash
GET /api/v1/customers/count
```

**Response (200):**
```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": 5
}
```

## ✅ Validation Rules

| Field | Rule | Example |
|-------|------|----------|
| **name** | Required, 2-100 chars | "John Doe" |
| **email** | Required, valid format, unique | "john@example.com" |
| **phone** | Optional, 9-15 digits | "+1234567890" |
| **address** | Optional, max 255 chars | "123 Main St" |

## ❌ Error Responses

### Validation Error (400)
```json
{
  "code": "VALIDATION_ERROR",
  "message": "Validation failed",
  "status": 400,
  "timestamp": "2025-01-20T10:35:00",
  "fieldErrors": [
    {
      "field": "email",
      "message": "Email must be valid"
    },
    {
      "field": "name",
      "message": "Name is required"
    }
  ]
}
```

### Conflict Error (409)
```json
{
  "code": "EMAIL_ALREADY_EXISTS",
  "message": "Customer with this email already exists",
  "status": 409,
  "timestamp": "2025-01-20T10:35:00"
}
```

### Not Found Error (404)
```json
{
  "code": "CUSTOMER_NOT_FOUND",
  "message": "Customer not found",
  "status": 404,
  "timestamp": "2025-01-20T10:35:00"
}
```

### Internal Error (500)
```json
{
  "code": "INTERNAL_ERROR",
  "message": "An unexpected error occurred",
  "status": 500,
  "timestamp": "2025-01-20T10:35:00"
}
```

## 📊 Database Schema

```sql
CREATE TABLE customers (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(20),
    address VARCHAR(255),
    is_active BOOLEAN NOT NULL DEFAULT true,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_email ON customers(email);
CREATE INDEX idx_created_at ON customers(created_at);
```

## 🧪 Testing

### Run Unit Tests
```bash
mvn test
```

### Run Integration Tests
```bash
mvn verify
```

### Test Coverage
```bash
mvn test jacoco:report
```

## 📝 Sample cURL Requests

### Create Customer
```bash
curl -X POST http://localhost:8080/api/v1/customers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "phone": "+1234567890",
    "address": "123 Main Street"
  }'
```

### Get Customer
```bash
curl -X GET http://localhost:8080/api/v1/customers/1
```

### Update Customer
```bash
curl -X PUT http://localhost:8080/api/v1/customers/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Doe",
    "email": "jane@example.com"
  }'
```

### Delete Customer
```bash
curl -X DELETE http://localhost:8080/api/v1/customers/1
```

### Search by Email
```bash
curl -X GET "http://localhost:8080/api/v1/customers/search/email?email=john@example.com"
```

### Search by Name
```bash
curl -X GET "http://localhost:8080/api/v1/customers/search/name?name=John"
```

### Get Count
```bash
curl -X GET http://localhost:8080/api/v1/customers/count
```

## 🏗️ Project Structure

```
customer-service/
├── src/main/java/com/customerservice/
│   ├── config/                    # Configuration classes
│   │   └── ApplicationConfig.java
│   ├── constants/                 # Constants and enums
│   │   └── Constants.java
│   ├── controller/                # REST Controllers
│   │   └── CustomerController.java
│   ├── dto/
│   │   ├── request/              # Request DTOs
│   │   │   ├── CreateCustomerRequest.java
│   │   │   └── UpdateCustomerRequest.java
│   │   └── response/             # Response DTOs
│   │       ├── ApiResponse.java
│   │       └── CustomerResponse.java
│   ├── entity/                   # JPA Entities
│   │   └── Customer.java
│   ├── exception/                # Exception handling
│   │   ├── CustomerServiceException.java
│   │   ├── ErrorResponse.java
│   │   └── GlobalExceptionHandler.java
│   ├── mapper/                   # DTO Mappers
│   │   └── CustomerMapper.java
│   ├── repository/               # Data access layer
│   │   └── CustomerRepository.java
│   ├── service/                  # Business logic
│   │   ├── CustomerService.java
│   │   ├── impl/
│   │   │   └── CustomerServiceImpl.java
│   │   └── notification/
│   │       ├── NotificationService.java
│   │       └── impl/
│   │           └── EmailNotificationServiceImpl.java
│   └── util/                     # Utility classes
├── src/test/java/                # Unit and Integration tests
├── src/main/resources/
│   └── application.properties    # Configuration
├── pom.xml                       # Maven configuration
├── Dockerfile                    # Docker image definition
├── docker-compose.yml            # Docker Compose configuration
└── README.md                     # This file
```

## 🔒 Security Considerations

- ✅ Input validation for all endpoints
- ✅ SQL injection protection (Hibernate ORM)
- ✅ Email uniqueness constraint
- ✅ Proper error handling without sensitive data leakage
- ✅ Structured logging for audit trails
- ⚠️ Add JWT authentication for production
- ⚠️ Add HTTPS/TLS for production
- ⚠️ Implement rate limiting
- ⚠️ Add CORS policy as needed

## 🚀 Performance Considerations

- ✅ Connection pooling configured (min: 5, max: 20)
- ✅ Database indexes on frequently queried columns
- ✅ Panache for efficient ORM queries
- ✅ Structured logging without verbose output

## 📚 External Integrations

### Email Service Integration
The `EmailNotificationServiceImpl` provides a template for integrating with:
- SendGrid
- AWS SES
- Mailgun
- Custom SMTP server

Update the `sendEmail()` method with your service provider's API.

## 🔍 Logging

Logs are configured in `application.properties`:
- Console output with DEBUG level in dev mode
- File output to `logs/customer-service.log`
- Structured JSON logging in production mode

## 📈 Monitoring & Metrics

To add Prometheus metrics:
```xml
<dependency>
  <groupId>io.quarkus</groupId>
  <artifactId>quarkus-micrometer-registry-prometheus</artifactId>
</dependency>
```

Metrics available at: `http://localhost:8080/q/metrics`

## 🤝 Contributing

1. Create a feature branch: `git checkout -b feature/your-feature`
2. Commit changes: `git commit -am 'Add feature'`
3. Push to branch: `git push origin feature/your-feature`
4. Open a Pull Request

## 📄 License

Apache License 2.0

## 📞 Support

For issues or questions, please create an issue in the repository.

---

**Last Updated:** January 20, 2025
**Quarkus Version:** 3.8.1
**Java Version:** 25