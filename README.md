![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3-green)
![Spring Security](https://img.shields.io/badge/Spring%20Security-JWT-blue)
![PostgreSQL](https://img.shields.io/badge/Database-PostgreSQL-blue)
![Maven](https://img.shields.io/badge/Build-Maven-red)

📌 Project Overview
•The Hospital Management System is a backend REST API built using Spring Boot to manage hospital operations such as patient management, 
doctor onboarding, appointment scheduling, and authentication.

The project demonstrates real-world backend development practices including role-based access, pagination, secure authentication,
DTO-based design, and layered architecture.

🛠 Tech Stack
•Java
•Spring Boot
•Spring Security
•JWT Authentication
•JPA / Hibernate
•PostgreSQL
•Maven
•Lombok

✨ Key Features
🔐 Authentication & Authorization
•User signup and login APIs
•JWT-based authentication
•Role-based access (Admin, Doctor, Patient)
•Secure access using Spring Security

👨‍⚕️ Doctor Management
•Admin can onboard new doctors
•Fetch list of all doctors
•Doctors can view their assigned appointments

🧑‍🤝‍🧑 Patient Management
•Admin can view all registered patients
•Pagination support for large datasets
•Patients can view their profile details

📅 Appointment Management
•Patients can create new appointments
•Doctors can view all their scheduled appointments
•Clean request & response DTOs for appointments

🔑 Authentication APIs
Method	Endpoint	Description
POST	/auth/signup	Register a new user
POST	/auth/login	Login and receive JWT token
🛠 Admin APIs
Method	Endpoint	Description
GET	/admin/patients	Get all patients (pagination supported)
POST	/admin/onBoardNewDoctor	Onboard a new doctor

👨‍⚕️ Doctor APIs
Method	Endpoint	Description
GET	/doctors/appointments	Get all appointments assigned to the logged-in doctor

🧑 Patient APIs
Method	Endpoint	Description
POST	/appointments	Create a new appointment
GET	/profile	Get patient profile

🗄 Database Design

Entities Used:
•User
•Patient
•Doctor
•Appointment

Highlights:
•Relational database design using MySQL
•DTO-based request/response handling
•Clean separation between entities and API contracts

🏗 Architecture
Controller Layer → Service Layer → Repository Layer → Database
•Controller: Handles API requests
•Service: Business logic
•Repository: Database interaction
•DTOs: Clean and secure data transfer

🔐 Security Implementation
•JWT-based stateless authentication
•Role-based API access
•Authentication context managed via Spring Security
•Secure extraction of logged-in user from SecurityContextHolder

🚀 How to Run Locally
Prerequisites
•Java 17+
PostgreSQL
Maven

Steps
git clone <your-repo-url>
cd hospital-management


Configure application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=your_username
spring.datasource.password=your_password
jwt.secret=your_secret_key

Run the application:
mvn spring-boot:run

📊 Project Scale
•10+ REST APIs
•JWT-based authentication & authorization
•Pagination for large datasets
•DTO-driven clean architecture
📌 Project Status

✅ Core backend APIs implemented
🚧 Frontend integration pending
🚧 Deployment pending

👩‍💻 Author

Anjali Tiwari
Java Backend Developer | Spring Boot | REST APIs
