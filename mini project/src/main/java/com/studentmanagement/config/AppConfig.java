package com.studentmanagement.config;

import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.service.FeeService;
import com.studentmanagement.service.StudentService;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * Spring Java-based Configuration
 * Demonstrates Dependency Injection using @Configuration and @Bean
 */
@Configuration
@Import(HibernateConfig.class)
public class AppConfig {
    
    @Autowired
    private SessionFactory hibernateSessionFactory;
    
    /**
     * StudentDAO bean - Data Access Layer
     * Injected with SessionFactory
     */
    @Bean
    public StudentDAO studentDAO() {
        StudentDAO dao = new StudentDAO();
        dao.setSessionFactory(hibernateSessionFactory);
        return dao;
    }
    
    /**
     * StudentService bean - Service Layer
     * Injected with StudentDAO
     */
    @Bean
    public StudentService studentService() {
        StudentService service = new StudentService();
        service.setStudentDAO(studentDAO());
        return service;
    }
    
    /**
     * FeeService bean - Service Layer for payment operations
     * Injected with StudentDAO
     * Demonstrates Dependency Injection
     */
    @Bean
    public FeeService feeService() {
        FeeService service = new FeeService();
        service.setStudentDAO(studentDAO());
        return service;
    }
}

