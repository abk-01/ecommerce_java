# AI-Powered E-Commerce Backend System

A comprehensive Spring Boot REST API for an e-commerce platform with intelligent product recommendation system powered by machine learning algorithms.

## Project Overview

This system handles core e-commerce functionalities including:
- **User Management**: Registration, profile updates, account management
- **Product Management**: Catalog management, search, filtering
- **Order Management**: Order creation, tracking, status management
- **AI Recommendations**: Intelligent product suggestions based on user behavior
- **Analytics**: Purchase history, trending products, user statistics

## Architecture

The project follows a clean, layered architecture:

```
Controller Layer (REST APIs)
        ↓
Service Layer (Business Logic)
        ↓
Repository Layer (Database Operations)
        ↓
Entity Layer (JPA/Hibernate Models)
        ↓
MySQL Database
```

## Technology Stack

- **Language**: Java 17
- **Framework**: Spring Boot 3.2.0
- **Build Tool**: Maven
- **Database**: MySQL 8.0+
- **ORM**: Hibernate/JPA
- **API**: RESTful Web Services
- **ML Algorithm**: Collaborative Filtering for Recommendations

## Project Structure

```
JavaPro/
├── src/
│   ├── main/
│   │   ├── java/com/ecommerce/
│   │   │   ├── controller/          # REST API Controllers
│   │   │   ├── service/             # Business Logic
│   │   │   ├── repository/          # Data Access Layer
│   │   │   ├── entity/              # JPA Entities
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── config/              # Configuration Classes
│   │   │   └── EcommerceApplication.java  # Main Application
│   │   └── resources/
│   │       └── application.properties     # Configuration
│   └── test/java/com/ecommerce/    # Unit Tests
└── pom.xml                          # Maven Dependencies
```

## Setup Instructions

### Prerequisites
- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.8+

### Database Setup

1. Create MySQL database:
```sql
CREATE DATABASE ecommerce_db;
USE ecommerce_db;
```

2. Create MySQL user (optional but recommended):
```sql
CREATE USER 'ecommerce_user'@'localhost' IDENTIFIED BY 'password';
GRANT ALL PRIVILEGES ON ecommerce_db.* TO 'ecommerce_user'@'localhost';
FLUSH PRIVILEGES;
```

### Application Configuration

Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=root
spring.datasource.password=root
```

### Build and Run

1. Build the project:
```bash
mvn clean package
```

2. Run the application:
```bash
mvn spring-boot:run
```

3. Access the API:
```
http://localhost:8080/api
```

## REST API Endpoints

### User Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users/register` | Register new user |
| GET | `/api/users/{userId}` | Get user by ID |
| GET | `/api/users/email/{email}` | Get user by email |
| GET | `/api/users/username/{username}` | Get user by username |
| GET | `/api/users` | Get all users |
| GET | `/api/users/active/all` | Get all active users |
| PUT | `/api/users/{userId}` | Update user profile |
| PUT | `/api/users/{userId}/activate` | Activate user |
| PUT | `/api/users/{userId}/deactivate` | Deactivate user |
| DELETE | `/api/users/{userId}` | Delete user |

### Product Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/products` | Add new product |
| GET | `/api/products/{productId}` | Get product by ID |
| GET | `/api/products` | Get all available products |
| GET | `/api/products/paginated` | Get products with pagination |
| GET | `/api/products/search` | Search products by keyword |
| GET | `/api/products/category/{category}` | Get products by category |
| GET | `/api/products/brand/{brand}` | Get products by brand |
| GET | `/api/products/best-selling` | Get best selling products |
| GET | `/api/products/most-viewed` | Get most viewed products |
| PUT | `/api/products/{productId}` | Update product |
| DELETE | `/api/products/{productId}` | Delete product |

### Order Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/orders` | Create new order |
| GET | `/api/orders/{orderId}` | Get order by ID |
| GET | `/api/orders/number/{orderNumber}` | Get order by order number |
| GET | `/api/orders` | Get all orders |
| GET | `/api/orders/user/{userId}` | Get orders by user |
| PUT | `/api/orders/{orderId}/status` | Update order status |
| PUT | `/api/orders/{orderId}/payment-status` | Update payment status |
| PUT | `/api/orders/{orderId}/tracking` | Update tracking number |
| PUT | `/api/orders/{orderId}/cancel` | Cancel order |

### AI Recommendations

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/recommendations/user/{userId}` | Get personalized recommendations |
| GET | `/api/recommendations/similar/{productId}` | Get similar products |
| GET | `/api/recommendations/trending` | Get trending products |
| POST | `/api/recommendations/track` | Track user behavior |

## Database Entities

### User
- userId, email, password, firstName, lastName, username
- phoneNumber, address, city, state, zipCode, country
- accountBalance, isActive, createdAt, updatedAt

### Product
- productId, productName, description, price, quantity
- category, brand, rating, viewCount, purchaseCount
- recommendationScore, isAvailable, createdAt, updatedAt

### Order
- orderId, user (FK), orderNumber, totalAmount
- orderStatus, paymentStatus, shippingAddress, trackingNumber
- createdAt, updatedAt

### OrderItem
- orderItemId, order (FK), product (FK), quantity
- unitPrice, totalPrice, createdAt

### UserBehavior
- behaviorId, user (FK), product (FK), actionType
- weightage, createdAt

## AI/ML Recommendation System

The system uses **Collaborative Filtering** with the following features:

### Recommendation Factors
1. **Category Preference (30%)**: Products in categories user has purchased from
2. **Product Rating (20%)**: Highly rated products get higher scores
3. **Purchase Frequency (30%)**: Products similar to user's purchases
4. **Product Popularity (20%)**: Trending and best-selling products

### Action Type Weightage
- VIEW: 1.0
- ADD_TO_CART: 2.0
- PURCHASE: 5.0
- REVIEW: 3.0
- WISHLIST: 2.5

### Recommendation Types
1. **Personalized Recommendations**: Based on user's complete behavior history
2. **Similar Products**: Products from same category with similar ratings
3. **Trending Products**: Most viewed and purchased products

## Sample API Requests

### Register User
```json
POST /api/users/register
{
  "email": "user@example.com",
  "password": "secure123",
  "firstName": "John",
  "lastName": "Doe",
  "username": "johndoe",
  "phoneNumber": "1234567890",
  "address": "123 Main St",
  "city": "New York",
  "state": "NY",
  "zipCode": "10001",
  "country": "USA"
}
```

### Add Product
```json
POST /api/products
{
  "productName": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "quantity": 50,
  "category": "Electronics",
  "brand": "Dell",
  "rating": 4.5
}
```

### Create Order
```json
POST /api/orders
{
  "userId": 1,
  "totalAmount": 999.99,
  "shippingAddress": "123 Main St, New York, NY 10001"
}
```

### Get Recommendations
```
GET /api/recommendations/user/1?limit=5
```

## Key Features

1. **User Management**: Complete user CRUD operations with authentication support
2. **Product Catalog**: Search, filter, and browse products with pagination
3. **Order Management**: Full order lifecycle management
4. **Smart Recommendations**: AI-powered product suggestions
5. **Analytics**: Track user behavior and generate insights
6. **RESTful API**: Clean and scalable REST endpoints
7. **Database Relationships**: Proper JPA relationships and constraints
8. **Error Handling**: Comprehensive exception handling
9. **Pagination**: Support for large datasets

## Future Enhancements

- User authentication with JWT tokens
- Payment gateway integration
- Email notifications
- Advanced ML models (Neural Networks, Deep Learning)
- Product reviews and ratings system
- Wishlist functionality
- Cart management system
- Admin dashboard
- Real-time inventory management

## Dependencies

Core dependencies included in `pom.xml`:
- spring-boot-starter-web
- spring-boot-starter-data-jpa
- spring-boot-starter-validation
- mysql-connector-java
- lombok
- commons-math (for ML algorithms)
- jackson-databind (JSON processing)

## Deployment

### Build Docker Image
```bash
mvn clean package
docker build -t ecommerce-backend .
docker run -p 8080:8080 ecommerce-backend
```

### Deploy to Cloud
The application can be deployed to:
- AWS EC2
- Azure App Service
- Google Cloud Run
- Heroku

## Testing

Run unit tests:
```bash
mvn test
```

## Performance Considerations

- Database indexing on frequently queried columns
- Connection pooling for database
- Lazy loading for entity relationships
- Pagination for large datasets
- Caching for recommendation data

## Security Considerations

- Input validation and sanitization
- SQL injection prevention through JPA
- CORS configuration for API access
- Password encryption (BCrypt recommended)
- Rate limiting (can be added)
- Authentication and authorization (JWT recommended)

## License

This project is open source and available under the MIT License.

## Author

Developed as an AI-Powered E-Commerce Backend System for educational and commercial purposes.

## Support

For issues and questions, please refer to the documentation or contact the development team.
