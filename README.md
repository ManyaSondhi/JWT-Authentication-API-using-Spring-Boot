# 🔐 JWT Authentication API using Spring Boot

## 🚀 Overview
This project is a **Spring Boot-based REST API** that demonstrates **JWT (JSON Web Token) Authentication**.  
It allows users to log in using credentials and receive a token, which is then used to access secured endpoints.

---

## 🛠️ Tech Stack
- Java  
- Spring Boot  
- MySQL  
- JWT (JSON Web Token)  
- Postman  

---

## ⚙️ Features
- User Login Authentication  
- JWT Token Generation  
- Secure API Endpoint  
- Database Integration using JPA  
- RESTful API Design  

---

## 🔗 API Endpoints

| Method | Endpoint | Description |
|--------|---------|------------|
| POST | `/api/login` | Authenticate user and generate JWT token |
| GET | `/api/hello` | Access secured API |

---

## 🧪 How to Test

### 🔹 Step 1: Login (Generate Token)

POST request:
http://localhost:8080/api/login?username=admin&password=admin


---

### 🔹 Step 2: Access API

GET request:
http://localhost:8080/api/hello


---

## 📸 Screenshots

### 🔹 POST API (Token Generation)
![POST](images/post.png)

---

### 🔹 GET API (API Access)
![GET](images/get.png)

---

### 🔹 Localhost Output
![Localhost](images/localhost.png)

---

### 🔹 Application Started (Console)
![Console](images/console.png)

---

## 🧠 Working

1. User sends login request with username and password  
2. Server validates credentials using database  
3. JWT token is generated  
4. Token is used to access secured APIs  

---

## 🏗️ Architecture

- **Controller** → Handles HTTP requests  
- **Service** → Business logic  
- **Repository** → Database operations  
- **Model** → Entity representation  

---

## ▶️ How to Run

git clone https://github.com/your-username/jwt-auth-api.git

cd jwt-auth-api
mvn spring-boot:run


---

## ⭐ Learning Outcomes

- Understanding JWT Authentication  
- Hands-on experience with Spring Boot  
- API testing using Postman  
- Database integration with JPA  

---

## 👩‍💻 Author

**Manya Sondhi**
