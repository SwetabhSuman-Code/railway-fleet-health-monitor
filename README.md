# 🚆 Railway Fleet Health Monitoring System

A backend system developed using Spring Boot and MySQL to monitor locomotive engine sensor data and compute real-time health scores.

---

## 🛠 Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA (Hibernate)
- MySQL
- Maven
- REST API

---

## 📌 Features

- Accepts engine sensor data (temperature, vibration, voltage)
- Calculates real-time engine health score
- Implements anomaly detection logic
- REST API endpoint for health calculation
- JPA-based relational database integration
- Automatic table creation using Hibernate

---

## 🚀 API Endpoint

GET Request:

```
http://localhost:8080/sensor/health?temperature=95&vibration=60&voltage=220
```

Response:

```
Engine Health Score: 40
```

---

## 🗄 Database

Database name:
```
fleet_health
```

Tables auto-generated:
- Engine
- SensorReading
- Alert

---

## ▶ How To Run

1. Clone the repository
2. Configure MySQL in `application.properties`
3. Create database:
   ```
   CREATE DATABASE fleet_health;
   ```
4. Run:
   ```
   .\mvnw spring-boot:run
   ```
5. Open browser and test API

---

## 📈 Future Improvements

- Store real-time sensor data in database
- Automatic alert generation
- JSON-based API responses
- Swagger API documentation