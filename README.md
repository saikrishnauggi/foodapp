# 🍔 Online Food Ordering Platform

A full-stack online food ordering system built using **Spring Boot, React, MySQL, and JWT Authentication**.

This project demonstrates secure authentication, role-based authorization, cart management, order processing, and admin-controlled inventory management.

---

## 🚀 Project Overview

This application allows customers to browse food items, add them to cart, and place orders securely.  
Admins can manage food inventory with proper role-based access control.

The system is built using modern backend security practices including stateless JWT authentication.

---

## 👥 User Roles

### 👤 Customer
- Register and login
- View available food items
- Add items to cart
- Remove items from cart
- Place orders
- View order history

### 👨‍💼 Admin
- Add new food items
- Update food details
- Soft delete food items
- Manage restaurant inventory

---

## 🧠 Key Features

- JWT-based stateless authentication
- Role-Based Access Control (RBAC)
- BCrypt password hashing
- Server-side user extraction from token (no hardcoded userId)
- Soft delete using `active` flag
- DTO-based request handling
- Layered backend architecture
- Cloud deployment ready

---

## 🛠️ Tech Stack

### Backend
- Java 22
- Spring Boot
- Spring Security (JWT)
- Spring Data JPA
- MySQL
- Maven

### Frontend
- React (Vite)
- Axios
- React Router

### Deployment
- Backend: Render
- Frontend: Vercel
- Database: Railway (MySQL)

---

## 🔐 Security Architecture

- On login, backend generates a JWT containing:
  - User email (subject)
  - User role
- Each request sends the token in the `Authorization` header.
- A custom `JwtFilter` validates the token.
- Spring Security extracts the user from the token.
- Role-based access is enforced using `hasRole()`.

The application is completely stateless (no sessions).

---

## 📂 Project Structure
backend/
├── controller/
├── service/
├── repository/
├── model/
├── security/
└── config/

frontend/
├── pages/
├── components/
├── context/
└── services/

---

## ⚙️ Running Locally

### Backend Setup

1. Clone the repository
2. Configure `application.properties`:
   spring.datasource.url=jdbc:mysql://localhost:3306/foodapp_db
   spring.datasource.username=root
   spring.datasource.password=yourpassword
3. Run the application:
   ./mvnw spring-boot:run


---

### Frontend Setup
   npm install
   npm run dev

---

## 🌍 Deployment

The project is deployed using free cloud services:

- MySQL → Railway
- Backend → Render
- Frontend → Vercel

Environment variables are used for:
- Database connection
- JWT secret
- Server port configuration

---

## 📌 API Endpoints

### Authentication
- `POST /api/auth/register`
- `POST /api/auth/login`

### Food
- `GET /api/foods` (Public)
- `POST /api/foods` (Admin)
- `PUT /api/foods/{id}` (Admin)
- `DELETE /api/foods/{id}` (Admin)

### Cart
- `POST /api/cart/add`
- `GET /api/cart`
- `DELETE /api/cart/remove/{id}`

### Orders
- `POST /api/orders/place`
- `GET /api/orders`

---

## 🏗️ Architectural Decisions

- Soft delete ensures order history remains intact.
- DTOs prevent direct entity exposure.
- Stateless JWT improves scalability.
- Role-based endpoint restriction enhances security.

---

## 🎯 Resume Summary

Developed a secure full-stack food ordering platform using Spring Boot and React. Implemented JWT-based authentication, role-based authorization, cart management, and admin inventory control. Deployed using Render, Railway, and Vercel.

---

## 📄 License

This project is for educational and demonstration purposes.
