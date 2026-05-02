package com.management;

import com.management.entity.Department;
import com.management.repository.DepartmentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(DepartmentRepository departmentRepository) {
        return args -> {
            if (departmentRepository.count() == 0) {
                departmentRepository.save(new Department("Engineering", "New York"));
                departmentRepository.save(new Department("Human Resources", "London"));
                departmentRepository.save(new Department("Marketing", "San Francisco"));
            }
        };
    }
}
