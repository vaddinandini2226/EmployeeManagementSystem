# Employee Management System

A **Spring Boot-based Employee Management System** that provides REST APIs to manage employee information. The application follows a layered architecture using **Controller, Service, Repository, and Model** components.

## 🚀 Features

* Add a new employee
* Retrieve employee details
* Retrieve all employees
* Update employee information
* Delete an employee
* Handle employee-not-found exceptions
* Global exception handling
* RESTful API architecture
* Database integration using Spring Data JPA

## 🛠️ Technologies Used

* **Java**
* **Spring Boot**
* **Spring Data JPA**
* **REST API**
* **Maven**
* **MySQL**
* **Git & GitHub**

## 📁 Project Structure

```text
EmployeeManagementSystem
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.bridgelabz.EmployeeManagementSystem
│   │   │       ├── controller
│   │   │       │   └── EmployeeController.java
│   │   │       │
│   │   │       ├── exception
│   │   │       │   ├── EmployeeNotFoundException.java
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       │
│   │   │       ├── model
│   │   │       │   └── Employee.java
│   │   │       │
│   │   │       ├── repository
│   │   │       │   └── EmployeeRepository.java
│   │   │       │
│   │   │       ├── service
│   │   │       │   ├── EmployeeService.java
│   │   │       │   └── EmployeeServiceImpl.java
│   │   │       │
│   │   │       └── EmployeeManagementSystemApplication.java
│   │   │
│   │   └── resources
│   │       └── application.properties
│   │
│   └── test
│       └── java
│           └── EmployeeManagementSystemApplicationTests.java
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── HELP.md
└── README.md
```

## ⚙️ Prerequisites

Before running the application, make sure you have:

* Java JDK 17 or later
* Maven
* MySQL Server
* Git

Verify Java installation:

```bash
java -version
```

Verify Maven installation:

```bash
mvn -version
```

## 🗄️ Database Configuration

Create a MySQL database for the application.

```sql
CREATE DATABASE employeedb;
```

Update the database configuration in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employeedb
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `your_password` with your MySQL password.

## ▶️ Running the Application

Clone the repository:

```bash
git clone https://github.com/vaddinandini2226/EmployeeManagementSystem.git
```

Navigate to the project:

```bash
cd EmployeeManagementSystem
```

Run the application using Maven:

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## 🔗 REST API Endpoints

| Method   | Endpoint          | Description        |
| -------- | ----------------- | ------------------ |
| `POST`   | `/employees`      | Add a new employee |
| `GET`    | `/employees`      | Get all employees  |
| `GET`    | `/employees/{id}` | Get employee by ID |
| `PUT`    | `/employees/{id}` | Update employee    |
| `DELETE` | `/employees/{id}` | Delete employee    |

## 📌 Example Employee JSON

```json
{
  "name": "Nandini",
  "salary": 50000,
  "department": "IT"
}
```

## 🧪 Testing

Run the test cases using:

```bash
mvn test
```

## 🏗️ Architecture

The application follows a layered architecture:

```text
Client
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
Database
```

### Controller

Handles incoming HTTP requests and provides REST API endpoints.

### Service

Contains the application's business logic.

### Repository

Uses Spring Data JPA to communicate with the database.

### Model

Represents the Employee entity stored in the database.

### Exception Handling

Custom exceptions and a global exception handler are used to provide appropriate error responses.

## 👩‍💻 Author

**Nandini**

GitHub: https://github.com/vaddinandini2226

## 📄 License

This project is created for learning and development purposes.
