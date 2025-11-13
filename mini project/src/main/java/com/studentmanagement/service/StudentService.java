package com.studentmanagement.service;

import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.model.Course;
import com.studentmanagement.model.Student;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Layer for Student operations
 * Demonstrates Spring Service layer with transaction management
 */
@Service
public class StudentService {
    
    private StudentDAO studentDAO;
    
    public void setStudentDAO(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }
    
    /**
     * Add a new student
     */
    @Transactional
    public Long addStudent(Student student) {
        return studentDAO.addStudent(student);
    }
    
    /**
     * Get student by ID
     */
    @Transactional(readOnly = true)
    public Student getStudentById(Long studentId) {
        return studentDAO.getStudentById(studentId);
    }
    
    /**
     * Get all students
     */
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }
    
    /**
     * Update student information
     */
    @Transactional
    public void updateStudent(Student student) {
        studentDAO.updateStudent(student);
    }
    
    /**
     * Delete a student
     */
    @Transactional
    public void deleteStudent(Long studentId) {
        studentDAO.deleteStudent(studentId);
    }
    
    /**
     * Assign a course to a student
     */
    @Transactional
    public void assignCourseToStudent(Long studentId, Long courseId) {
        Student student = studentDAO.getStudentById(studentId);
        Course course = studentDAO.getCourseById(courseId);
        
        if (student != null && course != null) {
            student.setCourse(course);
            studentDAO.updateStudent(student);
        } else {
            throw new RuntimeException("Student or Course not found");
        }
    }
    
    // ========== COURSE OPERATIONS ==========
    
    /**
     * Add a new course
     */
    @Transactional
    public Long addCourse(Course course) {
        return studentDAO.addCourse(course);
    }
    
    /**
     * Get course by ID
     */
    @Transactional(readOnly = true)
    public Course getCourseById(Long courseId) {
        return studentDAO.getCourseById(courseId);
    }
    
    /**
     * Get all courses
     */
    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return studentDAO.getAllCourses();
    }
    
    /**
     * Update course information
     */
    @Transactional
    public void updateCourse(Course course) {
        studentDAO.updateCourse(course);
    }
    
    /**
     * Delete a course
     */
    @Transactional
    public void deleteCourse(Long courseId) {
        studentDAO.deleteCourse(courseId);
    }
}

