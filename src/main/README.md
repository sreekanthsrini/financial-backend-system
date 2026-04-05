                Finance Backend System with Role-Based Access Control

PROJECT OVERVIEW
    This project is a backend system for a finance dashboard that manages financial records with role-based access control. It allows users to create, update, delete, and view income and expense data based on their roles (ADMIN, ANALYST, VIEWER).

The system provides REST APIs for financial record management, filtering by type, category, and date, and generating dashboard insights such as total income, total expense, and net balance. It is built using Spring Boot with a clean layered architecture and uses MySQL for data storage.

Validation and exception handling are implemented to ensure reliable and consistent API behavior.
        

TECH STACK
    Java 21 – Used as the core programming language to build the backend application with modern features and strong performance.

    Spring Boot – Used to develop RESTful APIs with a clean and structured architecture (Controller, Service, Repository layers) and to simplify backend development.

    Spring Data JPA – Used to handle database operations without writing manual SQL queries, enabling easy implementation of CRUD and filtering functionalities.

    MySQL – Used as the relational database to store user data and financial records persistently.
    Hibernate – Used as the JPA implementation to map Java objects (entities) to database tables and manage data automatically.

    Postman – Used to test all API endpoints, validate responses, and simulate different user roles during development.




PROJECT SETUP INSTRUCTION

## ⚙️ Setup Instructions

Follow the steps below to run the project locally:

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/finance-backend.git

```

---

### 2. Open the Project

Open the project in any IDE such as IntelliJ IDEA or VS Code.

---

### 3. Configure MySQL Database

* Create a database named:

```sql
finance_db
```

* Update `application.properties` with your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/finance_db
spring.datasource.username=root
spring.datasource.password=your_password
```

---

### 4. Install Dependencies & Run Application


Dependencies Used

spring-boot-starter-web
spring-boot-starter-data-jpa
spring-boot-starter-validation
mysql-connector-j
lombok
spring-boot-devtools
spring-boot-starter-test

```bash
./mvnw spring-boot:run
```

---

### 5. Access the Application

Server will start at:

```text
http://localhost:8080
```

---

###



## ✨ Features

* **User and Role Management**
  Supports creation and management of users with different roles (ADMIN, ANALYST, VIEWER) and allows controlling user status (active/inactive).

* **Financial Records CRUD Operations**
  Enables creating, reading, updating, and deleting financial records such as income and expenses.

* **Record Filtering**
  Allows filtering of financial data based on type (income/expense), category, and date for better data analysis.

* **Dashboard Summary APIs**
  Provides aggregated insights including total income, total expense, and net balance for financial overview.

* **Role-Based Access Control**
  Restricts actions based on user roles, ensuring only authorized users can perform specific operations.

* **Input Validation and Error Handling**
  Ensures data correctness using validation annotations and returns meaningful error responses using global exception handling.

* **Data Persistence (MySQL Database)**
  Stores all user and financial data securely using MySQL with JPA and Hibernate for efficient data management.



API END POINTS 
## 🌐 API Endpoints

### 👤 User APIs

* **Create User (Admin only)**
  POST `http://localhost:8080/users?role=ADMIN`

  Sample Data
      {
  "name": "Sreekanth",
  "email": "sree@gmail.com",
  "role": "ADMIN",
  "active": true
}

* **Get All Users**
  GET `http://localhost:8080/users?role=VIEWER`

* **Get User by ID**
  GET `http://localhost:8080/users/{id}?role=VIEWER`

* **Update User (Admin only)**
  PUT `http://localhost:8080/users/{id}?role=ADMIN`

* **Delete User (Admin only)**
  DELETE `http://localhost:8080/users/{id}?role=ADMIN`

* **Toggle User Status (Admin only)**
  PATCH `http://localhost:8080/users/{id}/toggle?role=ADMIN`

---

### 💰 Financial Record APIs

* **Create Record (Admin only)**
  POST `http://localhost:8080/records?role=ADMIN`
  Sample Data   

  {
  "amount": 5000,
  "type": "INCOME",
  "category": "Salary",
  "date": "2026-04-03",
  "note": "Monthly salary"
}

* **Get All Records**
  GET `http://localhost:8080/records?role=VIEWER`

* **Get Record by ID**
  GET `http://localhost:8080/records/{id}?role=VIEWER`

* **Update Record (Admin only)**
  PUT `http://localhost:8080/records/{id}?role=ADMIN`

* **Delete Record (Admin only)**
  DELETE `http://localhost:8080/records/{id}?role=ADMIN`

---

### 🔍 Filtering APIs

* **Filter by Type**
  GET `http://localhost:8080/records/type?type=INCOME`

* **Filter by Category**
  GET `http://localhost:8080/records/category?category=Food`

* **Filter by Date**
  GET `http://localhost:8080/records/date?date=2026-04-03`

---

### 📊 Dashboard APIs

* **Total Income**
  GET `http://localhost:8080/records/total-income`

* **Total Expense**
  GET `http://localhost:8080/records/total-expense`

* **Net Balance**
  GET `http://localhost:8080/records/net-balance`





API DOCUMENTATION
API documentation is provided via Postman collection included in this repository.

You can import the `postman_collection.json` file into Postman to test all APIs.



## 🚀 Future Improvements

* **Frontend Integration**  
  Develop a user-friendly frontend (React/Angular) to visualize financial data and interact with APIs.

* **Authentication & Authorization (JWT Security)**  
  Implement secure authentication using JWT tokens instead of passing roles as request parameters.

* **Role-Based Security using Spring Security**  
  Enforce role-based access control at the framework level for improved security and scalability.

* **Pagination & Sorting**  
  Implement pagination and sorting to efficiently handle large datasets.

* **Advanced Filtering & Search**  
  Enable combined filters and keyword-based search for enhanced data analysis.

* **Cloud Deployment**  
  Deploy the application on platforms like AWS, Render, or Railway for public access.

* **Performance Optimization**  
  Optimize database queries and introduce caching mechanisms for improved performance.
