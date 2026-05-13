# CricTrainee 🏏

CricTrainee is a Spring Boot backend application for managing cricket academy trainees.  
It helps store trainee details, manage fees, and perform basic CRUD operations using REST APIs.

---

## Features

- Add new trainee
- View all trainees
- Update trainee details
- Delete trainee
- Automatic remaining fee calculation
- MySQL database integration
- REST API based backend system

---

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok
- Postman
- Git & GitHub

---

## Project Structure
src/main/java/com/crictrainee
│
├── controller
├── service
├── repository
├── model

---


### Architecture Flow

Controller → Service → Repository → Database

---

## API Endpoints

### Get all trainees
GET `/api/trainees`

### Add trainee
POST `/api/trainees`

### Update trainee
PUT `/api/trainees/{id}`

### Delete trainee
DELETE `/api/trainees/{id}`

---

## Business Logic

Remaining fee is calculated automatically:
remainingFee = totalFee - feePaid


---

## Database

- MySQL is used as database
- Tables are auto-created using Hibernate
spring.jpa.hibernate.ddl-auto=update


---

## Future Improvements

- Input validation
- Swagger API documentation
- Authentication (JWT)
- Search & filtering
- Attendance module
- Coach & batch management
