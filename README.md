ShopSphere – E-commerce Management System
ShopSphere is a full-stack e-commerce web application developed using Java, Spring Boot, Thymeleaf, Spring Security, Spring Data JPA, and MySQL. The application is designed to provide a shopping experience for customers and management features for administrators.
Project status: In Progress

<img width="1442" height="673" alt="Screenshot 2026-12-13 131624" src="https://github.com/user-attachments/assets/73fb4fee-6925-4d49-a8a8-3e170f720489" />

<img width="1513" height="690" alt="Screenshot 2026-12-13 131543" src="https://github.com/user-attachments/assets/b39a5dd0-b03a-49c6-8735-f7cefbe8d181" />


Table of Contents
- Overview
- Technology Stack
- Features
- Application Modules
- Architecture
- Database Design
- Getting Started
- Configuration
- Running the Application
- Future Enhancements
- Author
Overview
ShopSphere is being developed to demonstrate the design and implementation of a Java-based e-commerce application. It follows a layered architecture to separate presentation, business logic, and data-access responsibilities.

The application has two main areas:
- Customer module: Supports account registration and login, product discovery, shopping cart, and profile-related functionality.
- Admin module: Provides management screens for products, categories, and customer records.
The user interface is rendered with Thymeleaf, while Spring Boot handles application logic and database integration.
Technology Stack
Layer	Technologies
Programming Language	Java
Backend Framework	Spring Boot
View Technology	Thymeleaf
Security	Spring Security
Persistence	Spring Data JPA, Hibernate
Database	MySQL
Build Tool	Maven
Frontend	HTML, CSS, JavaScript, Bootstrap
Version Control	Git, GitHub


Features
Customer
- Customer registration and login.
- Secure authentication using Spring Security.
- Browse the product catalogue.
- Search and sort products.
- View product information and prices.
- Add products to the shopping cart.
- View and manage cart items.
- View customer profile information.
Administrator
- Admin authentication and role-based access.
- Admin dashboard.
- Add, view, update, and manage products.
- Manage product categories.
- View and search customer records.
Application
- Layered architecture (Controller, Service, Repository).
- Entity relationships managed using JPA.
- MySQL database integration.
- Server-side page rendering with Thymeleaf.
- Form validation and exception handling.
Features are documented according to the current development scope. Functionality that is still being developed is listed under Future Enhancements rather than presented as completed.

Application Modules
Module	Responsibility
Authentication	Registration, login, and access control
Customer	Customer-facing pages and profile
Product	Product catalogue, search, and sorting
Category	Product category management
Cart	Shopping cart and cart item management
Admin	Administrative dashboard and management pages


Architecture
ShopSphere follows a layered architecture:
                Web Browser
                     |
                     v
          Thymeleaf Presentation Layer
                     |
                     v
              Controller Layer
                     |
                     v
                Service Layer
              (Business Logic)
                     |
                     v
             Repository Layer
              (Spring Data JPA)
                     |
                     v
                MySQL Database
Layer Responsibilities
- Controller: Handles incoming HTTP requests, validates input, and returns the appropriate view.
- Service: Contains business logic and coordinates application operations.
- Repository: Communicates with the database through Spring Data JPA.
- Entity: Represents database tables and relationships.
- Thymeleaf views: Render dynamic HTML pages using data supplied by controllers.
Database Design
The application uses MySQL with JPA/Hibernate for object-relational mapping.

Core entities currently used or developed include:
- User – customer/admin account information.
- Role – application roles and authorization.
- Address – addresses associated with a user.
- Category – product categories.
- Product – product details, pricing, and stock.
- ProductImage – product image information.
- Cart – a customer's shopping cart.
- CartItem – products and quantities stored in a cart.
Entity relationships are managed using JPA annotations such as @ManyToMany, @OneToMany, @ManyToOne, and @OneToOne, where appropriate.
Getting Started
Prerequisites
Install the following before running the application:
- JDK (the version configured in pom.xml)
- Maven (or the Maven Wrapper, if included)
- MySQL Server
- Git
- An IDE such as IntelliJ IDEA, Eclipse, or Spring Tool Suite
1. Clone the Repository
git clone https://github.com/sumedhyedke50/ShopSphere-E-commerce-Management-System.git
cd ShopSphere-E-commerce-Management-System
2. Create the MySQL Database
Open MySQL and create a database:
CREATE DATABASE shopsphere;
If your project uses a different database name, use that name in the application configuration.
3. Configure Database Credentials
Open src/main/resources/application.properties and configure the datasource settings. Use your own local MySQL username and password.
spring.datasource.url=jdbc:mysql://localhost:3306/shopsphere
spring.datasource.username=MYSQL_USERNAME
spring.datasource.password=MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
Do not commit real database passwords, API keys, or other secrets to GitHub. For a shared or production environment, use environment variables or an external secrets manager.
4. Build and Run
Using Maven:
mvn clean install
mvn spring-boot:run
On Windows, if the Maven Wrapper is included, you can use:
mvnw.cmd spring-boot:run
5. Open the Application
When the application has started successfully, open:
http://localhost:8080
The exact landing page and available routes depend on the controller mappings in the project.
Configuration Notes
- Confirm that MySQL is running before starting the application.
- Make sure the database name and credentials match your local configuration.
- Check the Java and Spring Boot versions in pom.xml.
- Never publish real user passwords or production credentials.
- If the project uses a different port or context path, update the local URL accordingly.
Future Enhancements
The following items can be added as the project evolves:
- Complete order placement and order history.
- Payment module and payment gateway integration.
- Order status tracking.
- Product reviews and ratings.
- Wishlist functionality.
- Email notifications.
- Automated unit and integration testing.
- API documentation, if REST endpoints are introduced.
Author
Sumedh Yedke

Java Developer | Spring Boot | MySQL
- GitHub: sumedhyedke50
- Project Repository: ShopSphere – E-commerce Management System
