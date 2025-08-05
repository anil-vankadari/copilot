package com.example.employeerecords;

import com.example.employeerecords.model.Employee;
import com.example.employeerecords.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EmployeeRecordsApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmployeeRecordsApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(EmployeeRepository repository) {
        return args -> {
            repository.save(new Employee(1L, "Alice", "Developer"));
            repository.save(new Employee(2L, "Bob", "Designer"));
            repository.save(new Employee(3L, "Charlie", "Manager"));
        };
    }
}
