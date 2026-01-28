Change Order System – Spring Boot REST API

A production-style backend application built with Spring Boot 3, Java 21, JPA, Flyway, Docker, and Postgres demonstrating clean architecture, validation, exception handling, and live API documentation with Swagger.

This project simulates how enterprise change requests are created, stored, validated, and retrieved in a real system.

🧠 What This Project Demonstrates

REST API design with Spring Boot

Separation of concerns (Controller → Service → Repository)

JPA/Hibernate with Postgres

Flyway database migrations

Validation and global exception handling

Dockerized database

Swagger / OpenAPI documentation

End-to-end CRUD testing from browser

⚡ Run This Project in 60 Seconds
1️⃣ Start the database
docker compose up -d

2️⃣ Build the project
mvn clean install

3️⃣ Run the Spring Boot app
mvn spring-boot:run


You should see Spring Boot start on port 8080.

4️⃣ Open Swagger UI
http://localhost:8080/swagger-ui/index.html

🧪 Test the API (No Postman Needed)
Create a Change Request

Use POST /change-requests

Example JSON:

{
  "title": "WMS Upgrade",
  "description": "Includes site expansion",
  "requestedByEmail": "john.doe@wms.com",
  "priority": "MEDIUM"
}


Click Try it out → Execute

You will receive a 201 Created and a generated id.

Retrieve the Change Request

Use GET /change-requests/{id}

Paste the id returned from the POST.

You will see the saved record from Postgres.

🗂️ Tech Stack
Technology	Purpose
Java 21	Language
Spring Boot 3	REST framework
Spring Data JPA	ORM layer
Postgres	Database
Flyway	Schema migrations
Docker	Containerized DB
Swagger / OpenAPI	Live API documentation
🧱 Architecture
Controller → Service → Repository → Postgres


Controllers handle HTTP

Services contain business logic

Repositories handle persistence

Flyway manages schema

Swagger documents everything automatically


👨‍💻 Why I Built This

This project was built to demonstrate practical backend engineering patterns used in real enterprise systems, focusing on clean design, maintainability, and testability.


🚀 How to Clone and Run
git clone https://github.com/<your-username>/change-order-system.git
cd change-order-system
docker compose up -d
mvn clean install
mvn spring-boot:run

Open:

http://localhost:8080/swagger-ui/index.html
