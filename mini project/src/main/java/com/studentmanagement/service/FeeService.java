package com.studentmanagement.service;

import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.model.Payment;
import com.studentmanagement.model.Student;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * FeeService - Service layer for fee payment and refund operations
 * Demonstrates Transaction Management using @Transactional
 * Ensures atomicity of payment or refund operations
 */
@Service
public class FeeService {
    
    private StudentDAO studentDAO;
    
    public void setStudentDAO(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }
    
    /**
     * Process fee payment
     * Transaction Management: If any step fails, entire transaction is rolled back
     * 
     * @param studentId Student ID
     * @param amount Payment amount
     * @return Payment ID if successful
     * @throws RuntimeException if student not found or insufficient balance
     */
    @Transactional
    public Long processPayment(Long studentId, Double amount) {
        if (amount <= 0) {
            throw new RuntimeException("Payment amount must be greater than zero");
        }
        
        // Get student
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            throw new RuntimeException("Student not found with ID: " + studentId);
        }
        
        // Deduct amount from student balance
        Double currentBalance = student.getBalance();
        if (currentBalance < amount) {
            throw new RuntimeException("Insufficient balance. Current balance: " + currentBalance);
        }
        
        // Update student balance
        student.setBalance(currentBalance - amount);
        studentDAO.updateStudent(student);
        
        // Create payment record
        Payment payment = new Payment(student, amount, "PAYMENT");
        payment.setPaymentDate(LocalDateTime.now());
        Long paymentId = studentDAO.addPayment(payment);
        
        // If any exception occurs above, transaction will be rolled back automatically
        return paymentId;
    }
    
    /**
     * Process refund
     * Transaction Management: If any step fails, entire transaction is rolled back
     * 
     * @param studentId Student ID
     * @param amount Refund amount
     * @return Payment ID if successful
     * @throws RuntimeException if student not found
     */
    @Transactional
    public Long processRefund(Long studentId, Double amount) {
        if (amount <= 0) {
            throw new RuntimeException("Refund amount must be greater than zero");
        }
        
        // Get student
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            throw new RuntimeException("Student not found with ID: " + studentId);
        }
        
        // Add amount to student balance (refund)
        Double currentBalance = student.getBalance();
        student.setBalance(currentBalance + amount);
        studentDAO.updateStudent(student);
        
        // Create refund payment record
        Payment payment = new Payment(student, amount, "REFUND");
        payment.setPaymentDate(LocalDateTime.now());
        Long paymentId = studentDAO.addPayment(payment);
        
        // If any exception occurs above, transaction will be rolled back automatically
        return paymentId;
    }
    
    /**
     * Get all payments for a student
     */
    @Transactional(readOnly = true)
    public List<Payment> getPaymentsByStudentId(Long studentId) {
        return studentDAO.getPaymentsByStudentId(studentId);
    }
    
    /**
     * Get all payments
     */
    @Transactional(readOnly = true)
    public List<Payment> getAllPayments() {
        return studentDAO.getAllPayments();
    }
    
    /**
     * Get student balance
     */
    @Transactional(readOnly = true)
    public Double getStudentBalance(Long studentId) {
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            throw new RuntimeException("Student not found with ID: " + studentId);
        }
        return student.getBalance();
    }
}

