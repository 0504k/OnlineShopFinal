# OnlineShopFinal – Online Shopping System

## 1. Project Overview

OnlineShopFinal is a web-based online shopping application developed using Java and Spring Boot.

The system provides a simple shopping interface for viewing products and an administration panel for managing store information, products, customers, and orders.

The project demonstrates Object-Oriented Programming, layered architecture, database integration, and dependency injection.

## 2. Technologies

- Java 17
- Spring Boot 3.5.9
- Spring JDBC
- H2 Database
- Thymeleaf
- Maven
- HTML and CSS
- IntelliJ IDEA

## 3. Main Features

### Customer Interface
- Home page
- Product catalog
- Product details
- Customer registration

### Admin Panel
- View products
- Add new products
- Delete products
- Manage customer information
- View orders

## 4. Project Architecture

The application follows a layered architecture:

- **Model:** Represents the main entities, including Product, Customer, Order, and OrderItem.
- **Repository:** Handles database operations and data access.
- **Service:** Contains business logic and communicates with the repository layer.
- **Controller:** Handles web requests and connects the user interface with the application logic.

Dependency Injection is used to connect application components.

## 5. Database

The project uses an H2 relational database.

Main database entities:
- Products
- Customers
- Orders
- Order Items

The database stores product information, customer records, and order-related data.

## 6. How to Run the Project

### Requirements
- Java JDK 17
- Maven
- IntelliJ IDEA or another Java IDE

### Installation

1. Clone the repository:

   `git clone https://github.com/0504k/OnlineShopFinal.git`

2. Open the project in IntelliJ IDEA.

3. Make sure Java 17 is configured.

4. Run the application:

   `mvn spring-boot:run`

5. Open the application in your browser:

   `http://localhost:8080`

## 7. Project Structure

The source code is organized into the following main layers:

- `controller`
- `model`
- `repository`
- `service`

Configuration and database initialization files are located in the resources directory.

## 8. Live Website

Website URL: To be added after deployment.

## 9. Author

**Fatima Melisova**

Ala-Too International University  
Group: COMFCI 25
