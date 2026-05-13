# Spring Boot URL Shortener API

## 🚀 Overview
A RESTful backend application built using Spring Boot that allows users to shorten URLs, retrieve original URLs, and track analytics such as click count.

---

## 🔧 Features
- Shorten long URLs into unique short codes
- Retrieve original URL using short code
- Click tracking and analytics
- REST API endpoints
- Tested using Postman

---

## 🌐 API Endpoints

### 1. Shorten URL
GET /shorten?url=https://example.com

Response:
Short URL: http://localhost:8080/abc123

---

### 2. Open URL
GET /{code}

Response:
Opening URL: https://example.com

---

### 3. Analytics
GET /analytics

Response:
{
  "abc123": {
    "originalURL": "https://example.com",
    "shortCode": "abc123",
    "clicks": 2
  }
}

---

## 🛠️ Tech Stack
- Java
- Spring Boot
- REST API
- HashMap (in-memory storage)
- Postman (API testing)

---

## 🔮 Future Enhancements
- Database integration (MySQL/PostgreSQL)
- User authentication
- Expiry links
- QR code generation

---

## 👩‍💻 Author
Deepa S
