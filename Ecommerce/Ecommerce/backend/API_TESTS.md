# 🧪 TEST BACKEND APIs

# BASE URL: http://localhost:8080/api

---

## 1️⃣ TEST SIGNUP
### Request:
```
POST http://localhost:8080/api/users/signup
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "pass123"
}
```

### Expected Response:
```json
{
  "message": "Signup successful!",
  "userId": 1,
  "name": "John Doe",
  "email": "john@example.com"
}
```

Save **userId: 1** for next tests!

---

## 2️⃣ TEST LOGIN
### Request:
```
POST http://localhost:8080/api/users/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "pass123"
}
```

### Expected Response:
```json
{
  "message": "Login successful!",
  "userId": 1,
  "name": "John Doe",
  "email": "john@example.com"
}
```

---

## 3️⃣ ADD PRODUCT (Admin)
### Request:
```
POST http://localhost:8080/api/products
Content-Type: application/json

{
  "name": "Laptop",
  "category": "Electronics",
  "price": 50000,
  "image": "laptop.jpg"
}
```

### Response:
```json
{
  "message": "Product added!",
  "productId": 1
}
```

Save **productId: 1** for next tests!

---

## 4️⃣ GET ALL PRODUCTS
### Request:
```
GET http://localhost:8080/api/products
```

### Response:
```json
{
  "products": [
    {
      "id": 1,
      "name": "Laptop",
      "category": "Electronics",
      "price": 50000,
      "image": "laptop.jpg"
    }
  ],
  "count": 1
}
```

---

## 5️⃣ ADD TO CART **(USER-SPECIFIC)**
### Request:
```
POST http://localhost:8080/api/cart/add
Content-Type: application/json

{
  "userId": 1,
  "productId": 1,
  "quantity": 2
}
```

### Response:
```json
{
  "message": "Added to cart!",
  "cartId": 1,
  "quantity": 2
}
```

---

## 6️⃣ GET USER'S CART **(USER-SPECIFIC)**
### Request:
```
GET http://localhost:8080/api/cart/1
```

### Response:
```json
{
  "cartItems": [
    {
      "id": 1,
      "user": {"id": 1, "name": "John Doe", ...},
      "product": {"id": 1, "name": "Laptop", "price": 50000, ...},
      "quantity": 2
    }
  ],
  "totalPrice": 100000,
  "itemCount": 1
}
```

---

## 7️⃣ UPDATE CART QUANTITY
### Request:
```
PUT http://localhost:8080/api/cart/update
Content-Type: application/json

{
  "userId": 1,
  "productId": 1,
  "quantity": 5
}
```

---

## 8️⃣ REMOVE FROM CART
### Request:
```
DELETE http://localhost:8080/api/cart/1/1
```
(Format: /cart/{userId}/{productId})

---

## 9️⃣ CLEAR CART ON LOGOUT
### Request:
```
DELETE http://localhost:8080/api/cart/clear/1
```
(Format: /cart/clear/{userId})

### Response:
```json
{
  "message": "Cart cleared!"
}
```

---

## 🧪 TEST WITH POSTMAN/CURL

### Using Postman:
1. Download: https://www.postman.com/
2. Create requests with base URL: http://localhost:8080/api
3. Select POST/GET/DELETE methods
4. Add JSON body
5. Click Send

### Using cURL (Command Line):
```bash
# Signup
curl -X POST http://localhost:8080/api/users/signup `
  -H "Content-Type: application/json" `
  -d '{\"name\":\"John\",\"email\":\"john@test.com\",\"password\":\"pass123\"}'

# Login
curl -X POST http://localhost:8080/api/users/login `
  -H "Content-Type: application/json" `
  -d '{\"email\":\"john@test.com\",\"password\":\"pass123\"}'

# Get Cart
curl -X GET http://localhost:8080/api/cart/1
```

---

## 🎯 KEY POINTS (THE FIX!)

✅ **Each user has separate cart** - Data stored in DB with userId
✅ **Cart persists across sessions** - Stored in MySQL
✅ **Logout clears cart** - `/cart/clear/{userId}` on logout
✅ **No localStorage issues** - All cart data in backend

---

