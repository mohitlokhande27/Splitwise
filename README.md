# Splitwise - Expense Sharing Application

A Spring Boot application for managing shared expenses and settling up between users.

## Features
- User management
- Group creation
- Expense tracking
- Settle up functionality with optimized transactions
- Support for different expense types (EQUAL, EXACT, PERCENTAGE)

## Technologies Used
- Java 17
- Spring Boot 3.5.7
- Spring Data JPA
- MySQL
- Lombok

## Setup
1. Clone the repository
2. Create MySQL database `splitwise`
3. Update `application.properties` with your MySQL credentials:
```properties
   spring.datasource.username=splitwise_user
   spring.datasource.password=password123
```
4. Run the application

## Database Setup
```sql
CREATE DATABASE splitwise;
CREATE USER 'splitwise_user'@'localhost' IDENTIFIED BY 'password123';
GRANT ALL PRIVILEGES ON splitwise.* TO 'splitwise_user'@'localhost';
FLUSH PRIVILEGES;
```

## Author
Mohit Lokhande