package com.studentmanagement;

import com.studentmanagement.config.AppConfig;
import com.studentmanagement.model.Course;
import com.studentmanagement.model.Payment;
import com.studentmanagement.model.Student;
import com.studentmanagement.service.FeeService;
import com.studentmanagement.service.StudentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.Scanner;

/**
 * Main Application Class
 * Console-based interface for Student Management System
 * Demonstrates Spring + Hibernate Integration
 */
public class MainApp {
    
    private static ApplicationContext context;
    private static StudentService studentService;
    private static FeeService feeService;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        // Initialize Spring Application Context
        context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        // Get beans from Spring container (Dependency Injection)
        studentService = context.getBean(StudentService.class);
        feeService = context.getBean(FeeService.class);
        
        scanner = new Scanner(System.in);
        
        System.out.println("==========================================");
        System.out.println("  Online Student Management System");
        System.out.println("  Spring + Hibernate Integration");
        System.out.println("==========================================");
        System.out.println();
        
        // Initialize with sample data
        initializeSampleData();
        
        // Main menu loop
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getChoice();
            
            try {
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        addCourse();
                        break;
                    case 3:
                        viewAllStudents();
                        break;
                    case 4:
                        viewAllCourses();
                        break;
                    case 5:
                        viewStudentById();
                        break;
                    case 6:
                        updateStudent();
                        break;
                    case 7:
                        assignCourseToStudent();
                        break;
                    case 8:
                        deleteStudent();
                        break;
                    case 9:
                        processPayment();
                        break;
                    case 10:
                        processRefund();
                        break;
                    case 11:
                        viewStudentPayments();
                        break;
                    case 12:
                        viewAllPayments();
                        break;
                    case 13:
                        running = false;
                        System.out.println("\nThank you for using Student Management System!");
                        break;
                    default:
                        System.out.println("\nInvalid choice! Please try again.");
                }
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
                e.printStackTrace();
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
        ((AnnotationConfigApplicationContext) context).close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1.  Add Student");
        System.out.println("2.  Add Course");
        System.out.println("3.  View All Students");
        System.out.println("4.  View All Courses");
        System.out.println("5.  View Student by ID");
        System.out.println("6.  Update Student");
        System.out.println("7.  Assign Course to Student");
        System.out.println("8.  Delete Student");
        System.out.println("9.  Process Fee Payment");
        System.out.println("10. Process Refund");
        System.out.println("11. View Student Payments");
        System.out.println("12. View All Payments");
        System.out.println("13. Exit");
        System.out.println("===============================");
        System.out.print("Enter your choice: ");
    }
    
    private static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void initializeSampleData() {
        try {
            // Check if data already exists
            List<Course> courses = studentService.getAllCourses();
            if (courses.isEmpty()) {
                System.out.println("Initializing sample data...");
                
                // Add sample courses
                Course course1 = new Course("Java Programming", 6);
                Course course2 = new Course("Spring Framework", 3);
                Course course3 = new Course("Hibernate ORM", 2);
                
                studentService.addCourse(course1);
                studentService.addCourse(course2);
                studentService.addCourse(course3);
                
                // Add sample students
                Student student1 = new Student("John Doe", course1, 5000.0);
                Student student2 = new Student("Jane Smith", course2, 3000.0);
                Student student3 = new Student("Bob Johnson", null, 2000.0);
                
                studentService.addStudent(student1);
                studentService.addStudent(student2);
                studentService.addStudent(student3);
                
                System.out.println("Sample data initialized successfully!");
            }
        } catch (Exception e) {
            System.out.println("Error initializing sample data: " + e.getMessage());
        }
    }
    
    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Enter initial balance: ");
        Double balance = Double.parseDouble(scanner.nextLine().trim());
        
        Student student = new Student(name, null, balance);
        Long studentId = studentService.addStudent(student);
        System.out.println("Student added successfully! Student ID: " + studentId);
    }
    
    private static void addCourse() {
        System.out.println("\n--- Add Course ---");
        System.out.print("Enter course name: ");
        String courseName = scanner.nextLine().trim();
        
        System.out.print("Enter duration (in months): ");
        Integer duration = Integer.parseInt(scanner.nextLine().trim());
        
        Course course = new Course(courseName, duration);
        Long courseId = studentService.addCourse(course);
        System.out.println("Course added successfully! Course ID: " + courseId);
    }
    
    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.printf("%-10s %-30s %-30s %-15s%n", "ID", "Name", "Course", "Balance");
            System.out.println("------------------------------------------------------------------------");
            for (Student student : students) {
                System.out.printf("%-10s %-30s %-30s %-15.2f%n",
                    student.getStudentId(),
                    student.getName(),
                    student.getCourse() != null ? student.getCourse().getCourseName() : "Not Enrolled",
                    student.getBalance());
            }
        }
    }
    
    private static void viewAllCourses() {
        System.out.println("\n--- All Courses ---");
        List<Course> courses = studentService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            System.out.printf("%-10s %-40s %-15s%n", "ID", "Course Name", "Duration (months)");
            System.out.println("------------------------------------------------------------");
            for (Course course : courses) {
                System.out.printf("%-10s %-40s %-15s%n",
                    course.getCourseId(),
                    course.getCourseName(),
                    course.getDuration());
            }
        }
    }
    
    private static void viewStudentById() {
        System.out.println("\n--- View Student by ID ---");
        System.out.print("Enter student ID: ");
        Long studentId = Long.parseLong(scanner.nextLine().trim());
        
        Student student = studentService.getStudentById(studentId);
        if (student != null) {
            System.out.println("\nStudent Details:");
            System.out.println("ID: " + student.getStudentId());
            System.out.println("Name: " + student.getName());
            System.out.println("Course: " + (student.getCourse() != null ? student.getCourse().getCourseName() : "Not Enrolled"));
            System.out.println("Balance: " + student.getBalance());
        } else {
            System.out.println("Student not found with ID: " + studentId);
        }
    }
    
    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        System.out.print("Enter student ID: ");
        Long studentId = Long.parseLong(scanner.nextLine().trim());
        
        Student student = studentService.getStudentById(studentId);
        if (student == null) {
            System.out.println("Student not found with ID: " + studentId);
            return;
        }
        
        System.out.print("Enter new name (or press Enter to keep current): ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) {
            student.setName(name);
        }
        
        System.out.print("Enter new balance (or press Enter to keep current): ");
        String balanceStr = scanner.nextLine().trim();
        if (!balanceStr.isEmpty()) {
            student.setBalance(Double.parseDouble(balanceStr));
        }
        
        studentService.updateStudent(student);
        System.out.println("Student updated successfully!");
    }
    
    private static void assignCourseToStudent() {
        System.out.println("\n--- Assign Course to Student ---");
        System.out.print("Enter student ID: ");
        Long studentId = Long.parseLong(scanner.nextLine().trim());
        
        System.out.print("Enter course ID: ");
        Long courseId = Long.parseLong(scanner.nextLine().trim());
        
        studentService.assignCourseToStudent(studentId, courseId);
        System.out.println("Course assigned to student successfully!");
    }
    
    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        System.out.print("Enter student ID: ");
        Long studentId = Long.parseLong(scanner.nextLine().trim());
        
        Student student = studentService.getStudentById(studentId);
        if (student == null) {
            System.out.println("Student not found with ID: " + studentId);
            return;
        }
        
        System.out.print("Are you sure you want to delete student " + student.getName() + "? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("yes")) {
            studentService.deleteStudent(studentId);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    private static void processPayment() {
        System.out.println("\n--- Process Fee Payment ---");
        System.out.print("Enter student ID: ");
        Long studentId = Long.parseLong(scanner.nextLine().trim());
        
        System.out.print("Enter payment amount: ");
        Double amount = Double.parseDouble(scanner.nextLine().trim());
        
        try {
            Long paymentId = feeService.processPayment(studentId, amount);
            Double newBalance = feeService.getStudentBalance(studentId);
            System.out.println("Payment processed successfully! Payment ID: " + paymentId);
            System.out.println("New balance: " + newBalance);
        } catch (Exception e) {
            System.out.println("Payment failed: " + e.getMessage());
        }
    }
    
    private static void processRefund() {
        System.out.println("\n--- Process Refund ---");
        System.out.print("Enter student ID: ");
        Long studentId = Long.parseLong(scanner.nextLine().trim());
        
        System.out.print("Enter refund amount: ");
        Double amount = Double.parseDouble(scanner.nextLine().trim());
        
        try {
            Long paymentId = feeService.processRefund(studentId, amount);
            Double newBalance = feeService.getStudentBalance(studentId);
            System.out.println("Refund processed successfully! Payment ID: " + paymentId);
            System.out.println("New balance: " + newBalance);
        } catch (Exception e) {
            System.out.println("Refund failed: " + e.getMessage());
        }
    }
    
    private static void viewStudentPayments() {
        System.out.println("\n--- View Student Payments ---");
        System.out.print("Enter student ID: ");
        Long studentId = Long.parseLong(scanner.nextLine().trim());
        
        List<Payment> payments = feeService.getPaymentsByStudentId(studentId);
        if (payments.isEmpty()) {
            System.out.println("No payments found for this student.");
        } else {
            System.out.printf("%-10s %-30s %-15s %-20s %-15s%n", "ID", "Student", "Amount", "Date", "Type");
            System.out.println("--------------------------------------------------------------------------------");
            for (Payment payment : payments) {
                System.out.printf("%-10s %-30s %-15.2f %-20s %-15s%n",
                    payment.getPaymentId(),
                    payment.getStudent().getName(),
                    payment.getAmount(),
                    payment.getPaymentDate().toString(),
                    payment.getPaymentType());
            }
        }
    }
    
    private static void viewAllPayments() {
        System.out.println("\n--- All Payments ---");
        List<Payment> payments = feeService.getAllPayments();
        if (payments.isEmpty()) {
            System.out.println("No payments found.");
        } else {
            System.out.printf("%-10s %-30s %-15s %-20s %-15s%n", "ID", "Student", "Amount", "Date", "Type");
            System.out.println("--------------------------------------------------------------------------------");
            for (Payment payment : payments) {
                System.out.printf("%-10s %-30s %-15.2f %-20s %-15s%n",
                    payment.getPaymentId(),
                    payment.getStudent().getName(),
                    payment.getAmount(),
                    payment.getPaymentDate().toString(),
                    payment.getPaymentType());
            }
        }
    }
}

