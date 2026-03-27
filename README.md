# Address Book App (Spring Boot)

## 📌 Overview

Address Book App is a Spring Boot REST API project that manages contacts.
It follows a structured development approach using Use Cases (UCs) and demonstrates full backend development lifecycle.

---

## 🚀 Tech Stack

* Java 17 / 21
* Spring Boot
* Spring Web
* Spring Data JPA
* MySQL
* Lombok
* Validation API

---

## 📁 Project Structure

```
com.example.addressbookapp
│
├── controller
├── dto
├── model
├── repository
├── service
├── exception
└── AddressBookAppApplication.java
```

---

## ⚙️ Features

* REST API for Address Book management
* CRUD operations
* Service Layer abstraction
* In-memory storage (initial UC)
* Database persistence using JPA
* DTO Validation
* Global Exception Handling
* Lombok integration

---

## 🔄 API Endpoints

| Method | Endpoint        | Description       |
| ------ | --------------- | ----------------- |
| GET    | `/addressbook/` | Get all contacts  |
| GET    | `/get/{id}`     | Get contact by ID |
| POST   | `/create`       | Create contact    |
| PUT    | `/update/{id}`  | Update contact    |
| DELETE | `/delete/{id}`  | Delete contact    |

---

## ⚙️ Setup Instructions

### 1. Clone Repo

```
git clone <repo-url>
cd addressbookapp
```

### 2. Configure MySQL

```
spring.datasource.url=jdbc:mysql://localhost:3306/addressbook_service
spring.datasource.username=root
spring.datasource.password=your_password
```

---

### 3. Run Application

```
mvn spring-boot:run
```

---

## 🧪 Testing APIs

Example CURL:

```
curl -X GET http://localhost:8080/addressbook/
```

---

## 🔄 UC-Based Development Flow

| UC   | Description        |
| ---- | ------------------ |
| UC2  | REST Controller    |
| UC3  | DTO + Model        |
| UC4  | Service Layer      |
| UC5  | In-memory storage  |
| UC6  | DB Config          |
| UC7  | Repository         |
| UC8  | Entity             |
| UC9  | DB CRUD            |
| UC10 | Validation         |
| UC11 | Exception Handling |
| UC12 | Lombok             |

---

## 🌿 Git Workflow

Each UC implemented as:

```
feature/ucX-description
```

---

## 📚 Learning Outcomes

* Backend API development
* Spring Boot architecture
* Database integration
* Validation & exception design
* Clean coding practices

---

## 👨‍💻 Author

Tanmay
