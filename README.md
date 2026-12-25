# Student Management System – Spring Framework

## Project Overview
A Student Management System developed using the Core Spring Framework without Spring Boot. This application demonstrates Spring IoC, Dependency Injection, layered architecture, and CRUD operations.

## Technologies Used
- Java
- Core Spring Framework 6.2.14
- Maven
- Eclipse IDE
- In-Memory Storage using ArrayList

## Project Structure
```text
student-management-spring/
├── src/main/java/
│   └── com/training/student/
│       ├── Main.java
│       ├── model/
│       │   └── Student.java
│       ├── repository/
│       │   ├── StudentRepository.java
│       │   └── InMemoryStudentRepository.java
│       ├── service/
│       │   └── StudentService.java
│       └── config/
│           └── AppConfig.java
├── pom.xml
└── README.md
```

## Features
- Register a new student
- Display all students
- Search student by ID
- Update student details
- Delete student by ID
- Validate student information
- Prevent duplicate student IDs

## Spring Concepts Used
- IoC Container
- Dependency Injection
- Annotation-based Configuration
- `@Configuration`
- `@ComponentScan`
- `@Repository`
- `@Service`

## How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/Mounika24-20/student-management-spring.git
   ```
2. Import the project into Eclipse as an Existing Maven Project.
3. Wait for Maven dependencies to download.
4. Open `Main.java`.
5. Run as Java Application.

## Output
The application successfully performs student registration, listing, searching, updating, and deletion operations.

## Author
Mounika Boyapati

GitHub: https://github.com/Mounika24-20
