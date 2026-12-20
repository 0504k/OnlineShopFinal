# OnlineShopFinal
### Online Shopping Management System

**OnlineShopFinal** is a web-based online shopping application developed using Java and Spring Boot. The project demonstrates the development of a backend-oriented e-commerce system with database integration, product management, customer records, and order processing.

The application provides a structured approach to managing online shop data and demonstrates the practical use of modern Java development technologies.

---

##  Live Demo

**Live Application:** https://onlineshopfinal.onrender.com

**GitHub Repository:** https://github.com/0504k/OnlineShopFinal

The application is deployed on Render using Docker.

---

##  Project Objectives

The main objectives of this project are:

- To develop a functional online shopping web application.
- To apply object-oriented programming principles in Java.
- To implement a layered application architecture.
- To connect a Spring Boot application to a relational database.
- To manage products, customers, and customer orders.
- To practice web application development and deployment.
- To use GitHub for source code management.

---

##  Technologies and Tools

| Technology | Purpose |
|---|---|
| Java 17 | Main programming language |
| Spring Boot 3.5.9 | Application framework |
| Spring MVC | Web request handling |
| Thymeleaf | Server-side HTML rendering |
| Spring JDBC | Database operations |
| H2 Database | Relational database |
| Maven | Dependency and build management |
| Docker | Application containerization |
| HTML | Web page structure |
| CSS | Web page styling |
| Git & GitHub | Version control and source code hosting |
| Render | Cloud deployment platform |
| IntelliJ IDEA | Development environment |

---

##  Main Features

### 1. Product Management
- Store product information in the database.
- Display available products.
- Manage product names, descriptions, prices, quantities, and categories.
- Organize products by category.

### 2. Customer Management
- Store customer information.
- Maintain customer records.
- Connect customers with their orders.

### 3. Order Management
- Create and manage customer orders.
- Store order dates and order statuses.
- Associate orders with customers.
- Calculate and store order totals.

### 4. Order Items
- Connect products with individual orders.
- Store product quantities and prices.
- Maintain relationships between orders and products.

### 5. Database Integration
- Use H2 as the relational database.
- Initialize database tables using SQL scripts.
- Store and retrieve application data through Spring JDBC.

---

##  Project Architecture

The application follows a layered architecture to separate responsibilities and improve code organization.

```text
OnlineShopFinal
│
├── src
│   └── main
│       ├── java
│       │   └── com.onlineshop
│       │       ├── controller
│       │       ├── exception
│       │       ├── model
│       │       ├── repository
│       │       ├── service
│       │       └── OnlineShopApplication.java
│       │
│       └── resources
│           ├── templates
│           ├── application.properties
│           ├── application-render.properties
│           ├── schema.sql
│           └── data.sql
│
├── pom.xml
├── Dockerfile
└── README.md
```

### Architecture Components

- **Controller:** Handles incoming HTTP requests and connects the web layer with application services.
- **Model:** Represents the main entities of the online shop.
- **Repository:** Handles database access and SQL operations.
- **Service:** Contains business logic and application operations.
- **Exception:** Contains exception-handling classes.
- **Templates:** Stores HTML pages rendered using Thymeleaf.

---

##  Database Design

The application uses an H2 relational database.

The database contains four main tables:

| Table | Description |
|---|---|
| Products | Stores product details |
| Customers | Stores customer information |
| Orders | Stores customer orders |
| Order Items | Stores products included in each order |

### Database Relationships

- One customer can have multiple orders.
- Each order belongs to a customer.
- One order can contain multiple order items.
- Each order item is associated with a product.

SQL scripts are used to create the database structure and insert initial sample data.

---

##  Sample Products

The application includes the following sample products:

| Product | Price | Category |
|---|---:|---|
| Dress | $110 | Clothing |
| Coat | $400 | Clothing |
| Electric Toothbrush | $450 | Electronics |
| Smart Watch | $350 | Electronics |

---

##  Running the Project Locally

### Requirements
- Java Development Kit (JDK) 17
- IntelliJ IDEA
- Maven

### Installation Steps

1. Clone the repository:

```bash
git clone https://github.com/0504k/OnlineShopFinal.git
```

2. Open the project in IntelliJ IDEA.

3. Wait for Maven to download the required dependencies.

4. Run the main application class:

```text
OnlineShopApplication.java
```

5. Open the application in your browser:

```text
http://localhost:8080
```

---

##  Docker Configuration

The project includes a Dockerfile for containerization.

Docker is used to package the application and provide a consistent runtime environment.

The Docker image is built using a multi-stage build process:

1. Maven builds the Spring Boot application.
2. The generated JAR file is copied into a lightweight Java runtime image.
3. The application starts inside the Docker container.

---

##  Deployment

The application is deployed using **Render**.

Deployment configuration:

- Hosting platform: Render
- Runtime: Docker
- Java version: 17
- Application framework: Spring Boot
- Database: H2
- Deployment source: GitHub repository

The application is configured to use the Render environment profile.

**Live Website:** https://onlineshopfinal.onrender.com

---

##  Learning Outcomes

During the development of this project, I gained practical experience in:

- Developing Java applications using Spring Boot.
- Applying object-oriented programming concepts.
- Designing a layered software architecture.
- Working with relational databases and SQL.
- Implementing database operations using Spring JDBC.
- Building web applications with Thymeleaf.
- Managing project dependencies with Maven.
- Using Git and GitHub for version control.
- Creating Docker images.
- Deploying a web application to a cloud hosting platform.

---
---

## Domain Description

OnlineShopFinal is an e-commerce management system designed to demonstrate the main processes of an online store.

The system manages four main domain entities:

- **Product** — contains product name, description, price, quantity, and category.
- **Customer** — stores customer information.
- **Order** — represents a purchase made by a customer.
- **OrderItem** — connects products with orders and stores item quantities and prices.

The system uses relational database relationships to maintain data consistency. One customer can have multiple orders, and each order can contain multiple order items.

## Build and Run Instructions

### Prerequisites
- Java JDK 17
- Apache Maven
- Git

### Clone the repository

```bash
git clone https://github.com/0504k/OnlineShopFinal.git
cd OnlineShopFinal
```

### Run the application

```bash
mvn spring-boot:run
```

The application runs locally at:

http://localhost:8080

### Build the project

```bash
mvn clean package
```

## Endpoint List

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/` | Opens the main web page |
| GET | `/api/products` | Retrieves the product list |

**Note:** The endpoint list above includes the routes identified for the current project. Other controller routes should be added according to their actual `@GetMapping`, `@PostMapping`, `@PutMapping`, and `@DeleteMapping` annotations.

## Configuration and SQL Scripts

The project includes:

- `application.properties` — local application and database configuration.
- `application-render.properties` — deployment configuration for Render.
- `schema.sql` — database table definitions.
- `data.sql` — initial sample data.

---
##  Author

**Fatima Melisova**

Ala-Too International University

Project: OnlineShopFinal
