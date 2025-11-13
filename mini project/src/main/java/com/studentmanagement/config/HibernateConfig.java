package com.studentmanagement.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Environment;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

/**
 * Hibernate Configuration using Java-based configuration
 */
@Configuration
@EnableTransactionManagement
@PropertySource("classpath:application.properties")
public class HibernateConfig {
    
    @Value("${db.driver:com.mysql.cj.jdbc.Driver}")
    private String dbDriver;
    
    @Value("${db.url:jdbc:mysql://localhost:3306/student_management?createDatabaseIfNotExist=true}")
    private String dbUrl;
    
    @Value("${db.username:root}")
    private String dbUsername;
    
    @Value("${db.password:root}")
    private String dbPassword;
    
    /**
     * DataSource bean using HikariCP connection pool
     */
    @Bean
    public DataSource dataSource() {
        HikariConfig config = new HikariConfig();
        config.setDriverClassName(dbDriver);
        config.setJdbcUrl(dbUrl);
        config.setUsername(dbUsername);
        config.setPassword(dbPassword);
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(5);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);
        return new HikariDataSource(config);
    }
    
    /**
     * Hibernate SessionFactory bean
     */
    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        sessionFactory.setDataSource(dataSource);
        sessionFactory.setPackagesToScan("com.studentmanagement.model");
        
        Properties hibernateProperties = new Properties();
        hibernateProperties.put(Environment.DIALECT, "org.hibernate.dialect.MySQL8Dialect");
        hibernateProperties.put(Environment.SHOW_SQL, "false");
        hibernateProperties.put(Environment.FORMAT_SQL, "false");
        hibernateProperties.put(Environment.HBM2DDL_AUTO, "update");
        // Use Spring's session context for proper transaction management
        hibernateProperties.put(Environment.CURRENT_SESSION_CONTEXT_CLASS, "org.springframework.orm.hibernate5.SpringSessionContext");
        
        sessionFactory.setHibernateProperties(hibernateProperties);
        return sessionFactory;
    }
    
    /**
     * SessionFactory bean (wrapper to get actual SessionFactory from LocalSessionFactoryBean)
     * Depends on sessionFactory to ensure proper initialization order
     */
    @Bean
    @org.springframework.context.annotation.DependsOn("sessionFactory")
    public SessionFactory hibernateSessionFactory(LocalSessionFactoryBean sessionFactoryBean) throws Exception {
        // LocalSessionFactoryBean implements InitializingBean, so Spring will call afterPropertiesSet() automatically
        // This ensures the SessionFactory is fully initialized before we get it
        return sessionFactoryBean.getObject();
    }
    
    /**
     * Hibernate Transaction Manager bean
     * Depends on hibernateSessionFactory to ensure proper initialization order
     */
    @Bean
    @org.springframework.context.annotation.DependsOn("hibernateSessionFactory")
    public HibernateTransactionManager transactionManager(SessionFactory hibernateSessionFactory) {
        HibernateTransactionManager transactionManager = new HibernateTransactionManager();
        transactionManager.setSessionFactory(hibernateSessionFactory);
        return transactionManager;
    }
}

