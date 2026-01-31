package com.university.universityplatform;

import com.university.universityplatform.model.Student;
import com.university.universityplatform.service.StudentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UniversityplatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(UniversityplatformApplication.class, args);
    }

    // Initialize admin account on application startup
    @Bean
    CommandLineRunner init(StudentService studentService) {
        return args -> {
            // Check if admin already exists
            if (studentService.findByRegNo("admin001") == null) {
                Student admin = new Student();
                admin.setRegNo("admin001");
                admin.setName("Administrator");
                admin.setPassword("adminpass");
                admin.setRole("ADMIN");
                studentService.save(admin);
                System.out.println("Admin account created: regNo=admin001, password=adminpass");
            } else {
                System.out.println("Admin account already exists.");
            }
        };
    }
}
