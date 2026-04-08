# 🚀 BACKEND SETUP GUIDE

## STEP 1: Install MySQL

### Windows:
1. Download: https://dev.mysql.com/downloads/mysql/
2. Download MySQL Community Server (8.0 LTS)
3. Run the installer
4. Choose **Server Machine** setup type
5. Use **port 3306**
6. Choose **MySQL 8.0 Compatible** encoding
7. Set root password to: `root`
8. Install as service

### Or use XAMPP (Easier):
- Download: https://www.apachefriends.org/
- Install XAMPP
- Start MySQL from XAMPP Control Panel
- Credentials: root (no password)

---

## STEP 2: Create Database

### Option A: Using MySQL Command Line
```bash
mysql -u root -p
# When prompted, enter password: root

# Paste these commands:
CREATE DATABASE ecommerce_db;
SHOW DATABASES;
EXIT;
```

### Option B: Using DBeaver (GUI)
1. Download: https://dbeaver.io/
2. Create new connection (MySQL)
3. Host: localhost
4. Username: root
5. Password: root
6. Click "Finish"
7. Right-click "Databases" → New Database → Name: "ecommerce_db"

---

## STEP 3: Run Backend

### Terminal (PowerShell):
```bash
cd "c:\files\AU jupyter\Ecommerce\backend"
mvn spring-boot:run
```

### Or run JAR directly:
```bash
cd "c:\files\AU jupyter\Ecommerce\backend\target"
java -jar ecommerce-backend-1.0.0.jar
```

---

## STEP 4: Test Backend

### Check if running:
Open browser and go to:
```
http://localhost:8080/api/
```

### Test Signup API:
```
POST http://localhost:8080/api/users/signup
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

### Response:
```json
{
  "message": "Signup successful!",
  "userId": 1,
  "name": "John Doe",
  "email": "john@example.com"
}
```

---

## ✅ If you see output like this, BACKEND IS READY:

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_|\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.2.4)

Tomcat started on port(s): 8080 with context path '/api'
```

---

## 🔧 Troubleshooting

### ERROR: Cannot connect to MySQL
- Check if MySQL is running
- Verify username/password in application.properties
- Create database: `CREATE DATABASE ecommerce_db;`

### ERROR: Port 8080 already in use
Change port in `application.properties`:
```
server.port=8081
```

### ERROR: Dependency resolution failed
Run:
```bash
mvn clean install -U
```

---

## 📚 Backend Folder Structure

```
backend/
├── src/main/java/com/ecommerce/backend/
│   ├── EcommerceBackendApplication.java (Main class)
│   ├── entity/
│   │   ├── User.java (User table)
│   │   ├── Product.java (Product table)
│   │   └── Cart.java (Cart table - USER-SPECIFIC!)
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── ProductRepository.java
│   │   └── CartRepository.java
│   ├── service/
│   │   ├── UserService.java (Login/Signup logic)
│   │   └── CartService.java (Cart management)
│   └── controller/
│       ├── UserController.java (Auth APIs)
│       ├── CartController.java (Cart APIs)
│       └── ProductController.java (Product APIs)
├── src/main/resources/
│   └── application.properties (MySQL config)
├── pom.xml (Dependencies)
└── target/
    └── ecommerce-backend-1.0.0.jar (Executable)
```

---

## 📡 API Endpoints Ready

### User APIs:
- `POST /api/users/signup` ← Used in your signup.html
- `POST /api/users/login` ← Used in your login.html
- `POST /api/users/logout` ← Used on logout button
- `GET /api/users/{userId}` ← Get user profile

### Cart APIs:
- `POST /api/cart/add` ← Add to cart (USER-SPECIFIC!)
- `GET /api/cart/{userId}` ← Get user's cart
- `DELETE /api/cart/{userId}/{productId}` ← Remove from cart
- `PUT /api/cart/update` ← Update quantity
- `DELETE /api/cart/clear/{userId}` ← Clear cart on logout

### Product APIs:
- `GET /api/products` ← Get all products
- `GET /api/products/{id}` ← Get product by ID
- `POST /api/products` ← Add new product

---

## 🎯 IMPORTANT: Database Tables Created Automatically

When backend starts, Hibernate will create tables:
- `users` table
- `products` table
- `cart` table

✅ No manual SQL needed!

