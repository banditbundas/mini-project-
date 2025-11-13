package com.studentmanagement.dao;

import com.studentmanagement.model.Course;
import com.studentmanagement.model.Payment;
import com.studentmanagement.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data Access Object for Student operations
 * Demonstrates CRUD operations using Hibernate ORM
 */
@Repository
public class StudentDAO {
    
    private SessionFactory sessionFactory;
    
    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }
    
    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
    
    // ========== STUDENT CRUD OPERATIONS ==========
    
    /**
     * Create - Add a new student
     */
    public Long addStudent(Student student) {
        Session session = getCurrentSession();
        return (Long) session.save(student);
    }
    
    /**
     * Read - Get student by ID
     */
    public Student getStudentById(Long studentId) {
        Session session = getCurrentSession();
        return session.get(Student.class, studentId);
    }
    
    /**
     * Read - Get all students
     * Using join fetch to avoid N+1 query problem
     */
    public List<Student> getAllStudents() {
        Session session = getCurrentSession();
        Query<Student> query = session.createQuery(
            "SELECT DISTINCT s FROM Student s LEFT JOIN FETCH s.course", Student.class);
        return query.list();
    }
    
    /**
     * Update - Update student information
     */
    public void updateStudent(Student student) {
        Session session = getCurrentSession();
        session.update(student);
    }
    
    /**
     * Delete - Delete a student
     */
    public void deleteStudent(Long studentId) {
        Session session = getCurrentSession();
        Student student = session.get(Student.class, studentId);
        if (student != null) {
            session.delete(student);
        }
    }
    
    // ========== COURSE CRUD OPERATIONS ==========
    
    /**
     * Create - Add a new course
     */
    public Long addCourse(Course course) {
        Session session = getCurrentSession();
        return (Long) session.save(course);
    }
    
    /**
     * Read - Get course by ID
     */
    public Course getCourseById(Long courseId) {
        Session session = getCurrentSession();
        return session.get(Course.class, courseId);
    }
    
    /**
     * Read - Get all courses
     */
    public List<Course> getAllCourses() {
        Session session = getCurrentSession();
        Query<Course> query = session.createQuery("from Course", Course.class);
        return query.list();
    }
    
    /**
     * Update - Update course information
     */
    public void updateCourse(Course course) {
        Session session = getCurrentSession();
        session.update(course);
    }
    
    /**
     * Delete - Delete a course
     */
    public void deleteCourse(Long courseId) {
        Session session = getCurrentSession();
        Course course = session.get(Course.class, courseId);
        if (course != null) {
            session.delete(course);
        }
    }
    
    // ========== PAYMENT OPERATIONS ==========
    
    /**
     * Create - Add a payment record
     */
    public Long addPayment(Payment payment) {
        Session session = getCurrentSession();
        return (Long) session.save(payment);
    }
    
    /**
     * Read - Get all payments for a student
     */
    public List<Payment> getPaymentsByStudentId(Long studentId) {
        Session session = getCurrentSession();
        Query<Payment> query = session.createQuery(
            "from Payment where student.studentId = :studentId", Payment.class);
        query.setParameter("studentId", studentId);
        return query.list();
    }
    
    /**
     * Read - Get all payments
     */
    public List<Payment> getAllPayments() {
        Session session = getCurrentSession();
        Query<Payment> query = session.createQuery("from Payment", Payment.class);
        return query.list();
    }
}

