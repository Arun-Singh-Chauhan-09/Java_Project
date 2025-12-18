# Java E-Commerce Backend Application

## Project Overview
This project is a **Java-based E-Commerce Backend Application** developed as part of an academic university submission for the MEng Computer Science programme. The application provides a RESTful backend system that supports essential e-commerce operations such as user management, product management, and order processing.

The system is implemented using **Spring Boot** and follows a layered architecture approach (Controller → Service → Repository → Database). A relational database (MySQL) is used for persistent data storage, and SQL scripts are included to create and populate the database schema.

The primary objectives of this project are:
- To design and implement a clean RESTful backend architecture
- To demonstrate CRUD operations using Spring Boot and JPA
- To integrate a relational database using MySQL
- To follow Git and GitHub best practices for version control

---

## Tech Stack

- **Programming Language:** Java
- **Framework:** Spring Boot
- **Build Tool:** Maven
- **Database:** MySQL
- **ORM:** Spring Data JPA (Hibernate)
- **API Style:** RESTful APIs
- **Version Control:** Git & GitHub
- **API Testing Tool:** Postman
- **IDE:** IntelliJ IDEA / VS Code

---

## Project Structure

```
Java_Project/
│
├── .gitignore
├── README.md
├── 01_sql_schema_and_data.sql
│
├── api-collection/
│   └── Ecommerce - User APIs.postman_collection.json
│
├── diagrams/
│   └── ER.png
│
├── ecommerce-backend/
│   ├── pom.xml
│   └── src/main/java/com/ecommerce/
│       ├── controller/        # REST Controllers
│       ├── service/           # Business Logic Layer
│       ├── repository/        # JPA Repositories
│       ├── dao/               # Data Access Objects
│       ├── entity/            # JPA Entity Classes
│       └── exception/         # Global Exception Handling
│
└── src/main/resources/
    └── application.properties


---

## How to Run the Project

### Prerequisites
- Java 21 or higher
- Maven
- MySQL Server
- Git

### Steps to Run

1. **Clone the Repository**
```bash
git clone git@github.com:Arun-Singh-Chauhan-09/Java_Project.git
cd Java_Project
```

2. **Create and Populate Database**
- Open MySQL Workbench or MySQL CLI
- Execute the SQL script provided:
```sql
source 01_sql_schema_and_data.sql;
```

3. **Configure Database Connection**
Update the following properties in `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

4. **Build and Run the Application**
```bash
cd ecommerce-backend
mvn clean install
mvn spring-boot:run
```

5. **Access the Application**
The backend service will be available at:
```
http://localhost:8080
```

---

## API Endpoints (Overview)

### User APIs
- `POST /api/v1/users` – Create a new user
- `GET /api/v1/users/{id}` – Retrieve user by ID
- `PUT /api/v1/users/{id}` – Update user details
- `DELETE /api/v1/users/{id}` – Delete a user
- `GET /api/v1/users/all` – Retrieve all users

### Product APIs
- `POST /api/v1/products` – Add a new product
- `GET /api/v1/products/{id}` – Get product by ID
- `PUT /api/v1/products/{id}` – Update product
- `DELETE /api/v1/products/{id}` – Delete product
- `GET /api/v1/products/all` – Get all products

### Order APIs
- `POST /api/v1/orders/user/{userId}` – Place an order for a user
- `GET /api/v1/orders/{orderId}` – Get order by ID
- `GET /api/v1/orders/user/{userId}` – Get orders by user

---

## API Testing (Postman Collection)

All REST API endpoints implemented in this project were tested using **Postman**.

A Postman collection is included in the repository for demonstration and verification of API functionality.

**Location:**
```
api-collection/Ecommerce - User APIs.postman_collection.json
```

**The collection includes:**
- User CRUD operations
- Product CRUD operations
- Order creation and retrieval
- Search and filtering endpoints

The collection can be imported into Postman and executed against the locally running application at:
```
http://localhost:8080
```

---

## Database Schema

The application uses a relational database with the following main tables:

- **users** – Stores user information
- **products** – Stores product details and stock levels
- **orders** – Stores order metadata
- **order_items** – Stores product details associated with each order

### Relationships
- One user can place multiple orders
- One order can contain multiple order items
- Each order item references a single product

The complete schema and sample data are provided in:
```
01_sql_schema_and_data.sql
```

---

## Key Features

- RESTful backend architecture using Spring Boot
- CRUD operations for users and products
- Order management with relational mapping
- Global exception handling
- Clean separation of concerns using layered architecture
- SQL-based relational database design

---

## Version Control and Best Practices

- Git used for version control
- Repository hosted on GitHub
- SSH-based authentication configured
- Root-level `.gitignore` to exclude build artifacts and IDE files
- Maven `target/` directory excluded from version control

---

## Author

**Arun Singh Chauhan**  
MEng Computer Science  
Student Number: GH1052389

---

## Academic Declaration

This project is submitted as part of an academic assessment. All work presented is original and has been developed solely for educational purposes.

