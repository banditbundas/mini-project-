# Online Student Management System

A comprehensive Spring and Hibernate-based mini project demonstrating Dependency Injection, CRUD operations, and Transaction Management.

## Project Overview

The Online Student Management System allows administrators to manage students, their enrolled courses, and fee payments. The system provides a console-based interface to perform various operations while ensuring data consistency through transaction management.

## Technologies Used

- **Java 11+**
- **Spring Framework 5.3.21** (Core, Context, ORM, Transaction)
- **Hibernate ORM 5.6.9**
- **MySQL 8.0** (or compatible database)
- **Maven** (Dependency Management)
- **HikariCP** (Connection Pooling)
- **SLF4J & Logback** (Logging)

## Key Features

### 1. Dependency Injection (Spring Java-based Configuration)
- Uses `@Configuration` and `@Bean` annotations
- Demonstrates how `Student` depends on `Course`
- `FeeService` and `StudentService` are injected with `StudentDAO`

### 2. CRUD Operations (Hibernate ORM)
- **Create**: Add new students and courses
- **Read**: View all students, courses, and payments
- **Update**: Modify student information and course assignments
- **Delete**: Remove students and courses

### 3. Transaction Management
- Fee payment operations with automatic rollback on failure
- Refund processing with transaction integrity
- Uses `@Transactional` annotation for atomic operations

### 4. Spring + Hibernate Integration
- Layered architecture (DAO, Service, Model)
- Spring manages services and transactions
- Hibernate handles persistence logic

## Project Structure

```
Online-student-management/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── studentmanagement/
│   │   │           ├── config/
│   │   │           │   ├── AppConfig.java          # Spring Java-based Configuration
│   │   │           │   └── HibernateConfig.java     # Hibernate Configuration
│   │   │           ├── dao/
│   │   │           │   └── StudentDAO.java          # Data Access Layer
│   │   │           ├── model/
│   │   │           │   ├── Course.java              # Course Entity
│   │   │           │   ├── Payment.java             # Payment Entity
│   │   │           │   └── Student.java             # Student Entity
│   │   │           ├── service/
│   │   │           │   ├── FeeService.java          # Fee Payment/Refund Service
│   │   │           │   └── StudentService.java      # Student Management Service
│   │   │           └── MainApp.java                  # Main Application
│   │   └── resources/
│   │       ├── application.properties               # Database Configuration
│   │       └── logback.xml                          # Logging Configuration
│   └── test/
├── database/
│   └── schema.sql                                   # Database Schema
├── pom.xml                                          # Maven Dependencies
└── README.md                                        # Project Documentation
```

## Database Schema

### Tables

1. **courses**
   - `course_id` (BIGINT, Primary Key)
   - `course_name` (VARCHAR(100))
   - `duration` (INT) - Duration in months

2. **students**
   - `student_id` (BIGINT, Primary Key)
   - `name` (VARCHAR(100))
   - `course_id` (BIGINT, Foreign Key)
   - `balance` (DECIMAL(10,2))

3. **payments**
   - `payment_id` (BIGINT, Primary Key)
   - `student_id` (BIGINT, Foreign Key)
   - `amount` (DECIMAL(10,2))
   - `payment_date` (DATETIME)
   - `payment_type` (VARCHAR(20)) - "PAYMENT" or "REFUND"

## Setup Instructions

### Prerequisites

1. **Java JDK 11 or higher**
2. **MySQL 8.0 or higher** (or compatible database)
3. **Maven 3.6+**
4. **IDE** (IntelliJ IDEA, Eclipse, or VS Code)

### Step 1: Database Setup

1. Start MySQL server
2. Create database (or it will be created automatically):
   ```sql
   CREATE DATABASE student_management;
   ```
3. Update database credentials in `src/main/resources/application.properties`:
   ```properties
   db.url=jdbc:mysql://localhost:3306/student_management?createDatabaseIfNotExist=true
   db.username=your_username
   db.password=your_password
   ```

### Step 2: Build Project

```bash
# Navigate to project directory
cd Online-student-management

# Build project using Maven
mvn clean install
```

### Step 3: Run Application

```bash
# Run the main application
mvn exec:java -Dexec.mainClass="com.studentmanagement.MainApp"
```

Or run directly from IDE:
- Open `MainApp.java`
- Run as Java Application

## Usage Guide

### Main Menu Options

1. **Add Student** - Create a new student record
2. **Add Course** - Create a new course
3. **View All Students** - Display all enrolled students
4. **View All Courses** - Display all available courses
5. **View Student by ID** - Get details of a specific student
6. **Update Student** - Modify student information
7. **Assign Course to Student** - Enroll student in a course
8. **Delete Student** - Remove a student record
9. **Process Fee Payment** - Deduct payment from student balance
10. **Process Refund** - Add refund to student balance
11. **View Student Payments** - View payment history for a student
12. **View All Payments** - View all payment transactions
13. **Exit** - Close the application

### Example Workflow

1. **Add a Course**:
   - Select option 2
   - Enter course name: "Java Programming"
   - Enter duration: 6 months

2. **Add a Student**:
   - Select option 1
   - Enter student name: "John Doe"
   - Enter initial balance: 5000.00

3. **Assign Course to Student**:
   - Select option 7
   - Enter student ID: 1
   - Enter course ID: 1

4. **Process Payment**:
   - Select option 9
   - Enter student ID: 1
   - Enter payment amount: 2000.00
   - Balance will be deducted automatically

5. **Process Refund**:
   - Select option 10
   - Enter student ID: 1
   - Enter refund amount: 500.00
   - Balance will be added automatically

## Key Concepts Demonstrated

### 1. Dependency Injection

```java
@Configuration
public class AppConfig {
    @Bean
    public StudentDAO studentDAO() {
        StudentDAO dao = new StudentDAO();
        dao.setSessionFactory(sessionFactory);
        return dao;
    }
    
    @Bean
    public FeeService feeService() {
        FeeService service = new FeeService();
        service.setStudentDAO(studentDAO()); // Dependency Injection
        return service;
    }
}
```

### 2. Transaction Management

```java
@Transactional
public Long processPayment(Long studentId, Double amount) {
    // If any step fails, entire transaction rolls back
    Student student = studentDAO.getStudentById(studentId);
    student.setBalance(student.getBalance() - amount);
    studentDAO.updateStudent(student);
    Payment payment = new Payment(student, amount, "PAYMENT");
    return studentDAO.addPayment(payment);
}
```

### 3. Hibernate CRUD Operations

```java
// Create
public Long addStudent(Student student) {
    return (Long) session.save(student);
}

// Read
public Student getStudentById(Long studentId) {
    return session.get(Student.class, studentId);
}

// Update
public void updateStudent(Student student) {
    session.update(student);
}

// Delete
public void deleteStudent(Long studentId) {
    Student student = session.get(Student.class, studentId);
    session.delete(student);
}
```

## Error Handling

The application includes error handling for:
- Invalid input validation
- Database connection errors
- Transaction rollback on failures
- Student/Course not found scenarios
- Insufficient balance for payments

## Logging

Logs are written to:
- Console (INFO level)
- File: `logs/student-management.log`

## Future Enhancements

- Web-based interface using Spring MVC
- RESTful API endpoints
- User authentication and authorization
- Advanced reporting and analytics
- Email notifications
- Batch processing for bulk operations

## Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Verify MySQL is running
   - Check credentials in `application.properties`
   - Ensure database exists or `createDatabaseIfNotExist=true`

2. **ClassNotFoundException**
   - Run `mvn clean install` to download dependencies
   - Check Maven repository settings

3. **Transaction Rollback**
   - Check logs for specific error messages
   - Verify data integrity constraints

## License

This project is for educational purposes.

## Author

Created as a mini project demonstrating Spring and Hibernate integration.

