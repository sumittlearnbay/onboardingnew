CREATE DATABASE IF NOT EXISTS ai_waterfall_onboarding;
USE ai_waterfall_onboarding;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    experience_level VARCHAR(100),
    technical_skills TEXT,
    ai_skill_analysis TEXT,
    ai_recommended_phase VARCHAR(100),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO users (username, email, password, first_name, last_name, experience_level, technical_skills) VALUES 
('admin', 'admin@tcs.com', '$2a$10$encrypted-password', 'Admin', 'User', 'Senior', 'Java, Spring Boot, AI, Waterfall');