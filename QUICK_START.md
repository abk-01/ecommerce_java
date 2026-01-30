## 🚀 Quick Start Guide

### Prerequisites
- Java 17+ installed
- MySQL 8.0+ running
- Maven installed

### Step 1: Setup Database
```bash
# Open MySQL command line
mysql -u root -p

# Create database
CREATE DATABASE ecommerce_db;
EXIT;
```

### Step 2: Configure Application
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=root
spring.datasource.password=root
```

### Step 3: Build Project
```bash
cd JavaPro
mvn clean package
```

### Step 4: Run Application
```bash
mvn spring-boot:run
```

Server will start at: **http://localhost:8080/api**

### Step 5: Test the API

#### Register a User
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "user@example.com",
    "password": "pass123",
    "firstName": "John",
    "lastName": "Doe",
    "username": "johndoe",
    "phoneNumber": "9876543210",
    "city": "New York",
    "country": "USA"
  }'
```

#### Add a Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Laptop",
    "description": "Gaming Laptop",
    "price": 1299.99,
    "quantity": 10,
    "category": "Electronics",
    "brand": "Dell",
    "rating": 4.5
  }'
```

#### Get All Products
```bash
curl http://localhost:8080/api/products
```

#### Create an Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "totalAmount": 1299.99,
    "shippingAddress": "123 Main St, New York, NY"
  }'
```

#### Get Recommendations
```bash
curl http://localhost:8080/api/recommendations/user/1
```

#### Track User Behavior
```bash
curl -X POST "http://localhost:8080/api/recommendations/track?userId=1&productId=1&actionType=VIEW"
```

## 📁 Project Structure

```
JavaPro/
├── src/main/java/com/ecommerce/
│   ├── entity/              # Database models (5 classes)
│   ├── repository/          # Data access (5 interfaces)
│   ├── service/             # Business logic (4 services)
│   ├── controller/          # REST APIs (4 controllers)
│   ├── dto/                 # Data transfer objects (6 classes)
│   └── EcommerceApplication.java
├── src/main/resources/
│   └── application.properties
├── pom.xml                  # Maven configuration
├── README.md               # Full documentation
└── PROJECT_SUMMARY.md      # Project overview
```

## 🔗 Important Endpoints

| Feature | Endpoint |
|---------|----------|
| Register User | POST `/api/users/register` |
| Get All Products | GET `/api/products` |
| Search Products | GET `/api/products/search?keyword=laptop` |
| Create Order | POST `/api/orders` |
| Get Recommendations | GET `/api/recommendations/user/1` |
| Track Behavior | POST `/api/recommendations/track` |

## 🛠️ Development Commands

```bash
# Build
mvn clean package

# Run
mvn spring-boot:run

# Run tests
mvn test

# Skip tests during build
mvn clean package -DskipTests

# Check dependencies
mvn dependency:tree
```

## 📊 Database Tables Auto-Created

- `users` - User accounts
- `products` - Product catalog
- `orders` - Customer orders
- `order_items` - Order line items
- `user_behavior` - User interactions for ML

## ⚡ Key Features

✅ **User Management** - Registration, profile updates
✅ **Product Catalog** - Search, filter, browse
✅ **Order Processing** - Create, track, manage
✅ **AI Recommendations** - Smart product suggestions
✅ **Analytics** - User behavior tracking
✅ **RESTful APIs** - Clean and scalable endpoints

## 🐛 Troubleshooting

### MySQL Connection Error
```
Make sure MySQL is running:
Windows: Check Services or use MySQL Command Line Client
Mac/Linux: brew services start mysql
```

### Port Already in Use
```
Change port in application.properties:
server.port=8081
```

### Maven Build Fails
```
mvn clean
mvn install
```

## 📖 Additional Resources

- **README.md** - Complete API documentation
- **PROJECT_SUMMARY.md** - Project overview
- **pom.xml** - Dependencies and Maven config

## 🎯 What's Next?

1. Add JWT authentication
2. Integrate payment gateway
3. Add email notifications
4. Implement caching layer
5. Add unit tests
6. Deploy to cloud

---

**Happy Coding! 🚀**
