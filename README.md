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