# 💰 Expense Tracker API

A RESTful Expense Tracker Backend built using Spring Boot that helps users manage daily expenses, categorize spending, generate monthly summaries, and filter expenses efficiently.

## 🚀 Features

### 👤 User Management

* Create User
* Get User By ID
* Get All Users
* Update User Name
* Delete User
* Unique Email Validation

### 💸 Expense Management

* Create Expense
* Get Expense By ID
* Get All Expenses
* Update Expense
* Delete Expense
* Expense Ownership Protection

### 🔍 Filtering & Search

* Filter Expenses by Category
* Search Expenses by Title
* Filter Expenses by Date Range

### 📊 Analytics

* Monthly Expense Summary
* Total Spending
* Expense Count
* Category-wise Expense Breakdown

### 📄 Pagination

* Paginated Expense Retrieval
* Custom Page Size Support

### ✅ Validation & Error Handling

* Bean Validation
* Global Exception Handling
* Custom Error Responses
* Resource Not Found Handling
* Business Rule Validation

---

## 🛠 Tech Stack

* Java 21
* Spring Boot
* Spring Web
* Spring Data JPA
* MySQL
* Bean Validation (Hibernate Validator)
* Lombok
* Maven

---

## 📂 Project Structure

```text
com.example.expensetracker

├── controller
├── service
├── repository
├── entity
├── dto
│   ├── request
│   └── response
├── exception
├── enums
```

---

## 🗄 Database Design

### User

| Field | Type   |
| ----- | ------ |
| id    | Long   |
| name  | String |
| email | String |

### Expense

| Field       | Type          |
| ----------- | ------------- |
| id          | Long          |
| title       | String        |
| amount      | BigDecimal    |
| expenseDate | LocalDate     |
| category    | Category      |
| description | String        |
| createdAt   | LocalDateTime |
| user        | User          |

### Relationship

```text
User (1) --------> (Many) Expense
```

---

## 📌 API Endpoints

### User APIs

| Method | Endpoint    |
| ------ | ----------- |
| POST   | /users      |
| GET    | /users      |
| GET    | /users/{id} |
| PUT    | /users/{id} |
| DELETE | /users/{id} |

### Expense APIs

| Method | Endpoint      |
| ------ | ------------- |
| POST   | /expense      |
| GET    | /expense      |
| GET    | /expense/{id} |
| PUT    | /expense/{id} |
| DELETE | /expense/{id} |

### Filtering APIs

| Method | Endpoint                                            |
| ------ | --------------------------------------------------- |
| GET    | /expense/user/{userId}                              |
| GET    | /expense/category/{category}                        |
| GET    | /expense/search?keyword=value                       |
| GET    | /expense/date-range?start=yyyy-MM-dd&end=yyyy-MM-dd |

### Summary API

| Method | Endpoint                           |
| ------ | ---------------------------------- |
| GET    | /expense/summary?month=6&year=2026 |

### Pagination API

| Method | Endpoint                     |
| ------ | ---------------------------- |
| GET    | /expense/paged?page=0&size=5 |

---

## 📋 Sample Expense Request

```json
{
  "title": "Pizza",
  "amount": 250,
  "expenseDate": "2026-06-01",
  "category": "FOOD",
  "description": "Dominos",
  "userId": 1
}
```

---

## 📋 Sample Monthly Summary Response

```json
{
  "totalAmount": 850,
  "expenseCount": 3,
  "categoryBreakdown": {
    "FOOD": 250,
    "ENTERTAINMENT": 500,
    "TRAVEL": 100
  }
}
```

---

## 🎯 Concepts Practiced

* REST API Design
* DTO Pattern
* Layered Architecture
* Entity Relationships
* Bean Validation
* Exception Handling
* Derived Query Methods
* Query Parameters
* Pagination
* Business Logic Design
* API Testing with Postman

---

## 🔮 Future Improvements

* Swagger/OpenAPI Documentation
* Spring Security
* JWT Authentication
* User Login System
* Expense Dashboard Frontend
* Expense Export (CSV/PDF)
* Docker Deployment

---

## 👨‍💻 Author

**Syam Prasad**

Built as part of a structured Spring Boot backend learning journey focused on real-world API development and clean architecture principles.
