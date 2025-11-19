# Health Care Appointment Project

Full-stack appointment system using React, Spring Boot, and MySQL. Supports two roles:

- **Admin**: login with admin@gmail.com / admin, manage specialists, doctors, users, appointments, orders, and feedback.
- **User**: register/login, manage profile, password, book and view appointments.

Backend lives in backend/ (Spring Boot + JPA + MySQL). Frontend lives in frontend/ (React + fetch-based API client).

## Getting Started
1. Set up a MySQL database named healthcare.
2. Update backend/src/main/resources/application.properties with your credentials.
3. Run the Spring Boot app with mvn spring-boot:run.
4. From frontend/, install node dependencies (npm install) and start the UI (npm start).
