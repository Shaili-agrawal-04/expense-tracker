# Expense Tracker

A web-based Expense Tracker application developed using Java, Spring Boot, HTML, CSS, JavaScript and MySQL.

## Features

- User Registration
- User Login
- Dashboard
- Add Income and Expenses
- View Recent Transactions
- Edit Transactions
- Delete Transactions
- Expense Overview
- MySQL Database Integration

## Technologies Used

**Frontend:**
- HTML
- CSS
- JavaScript

**Backend:**
- Java
- Spring Boot
- Spring Data JPA
- REST API

**Database:**
- MySQL

## Project Structure

- `expense-tracker` – Frontend application
- `expense-tracker-backend` – Backend application
## Database Setup

This project uses MySQL as its database.

1. Open MySQL Workbench.
2. Connect to your local MySQL server.
3. Create the database using the following SQL command:

```sql
CREATE DATABASE expense_tracker;
```

4. Configure the database connection in the backend's `application.properties` file.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker
spring.datasource.username=root
spring.datasource.password=Star@Cloud94!Forest
```


## Developer

Developed as a BCA college minor project.
## How to Run the Project

### Prerequisites
- Java JDK
- IntelliJ IDEA
- MySQL Server
- Maven

### 1. Start the Backend
1. Open the `expense-tracker-backend` project in IntelliJ IDEA.
2. Configure the MySQL database connection.
3. Run the main Spring Boot application.
4. The backend runs on `http://localhost:8081`.

### 2. Start the Frontend
1. Open the `expense-tracker` project in IntelliJ IDEA.
2. Run its main Spring Boot application.
3. The frontend runs on `http://localhost:8080`.

### 3. Open the Application
Open your browser and visit:

`http://localhost:8080`

Register an account or log in to use the Expense Tracker.
## Application Screenshots

### Login Page
![Login Page](screenshots/login.png)

### Registration Page
![Registration Page](screenshots/register.png)

### Dashboard
![Dashboard](screenshots/dashboard.png)