package com.example.orm;

import com.example.orm.model.*;
import com.example.orm.repo.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDate;

@SpringBootApplication
public class OrmApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrmApplication.class, args);
    }

    @Bean
    CommandLineRunner demo(DepartmentRepository departments, EmployeeRepository employees,
                           ProjectRepository projects, EmployeeProfileRepository profiles, EmployeeProjectRepository assignments) {
        return args -> {
            Department engineering = departments.save(new Department("Engineering"));
            Employee ada = employees.save(new Employee("Ada Lovelace", "ada@example.com", engineering));
            profiles.save(new EmployeeProfile(ada, "+1-555-0100", "Building A"));
            Project platform = projects.save(new Project("Platform Migration",
                    new ProjectLocation("Seattle", "USA"), ProjectStatus.ACTIVE));
            assignments.save(new EmployeeProject(ada, platform, ProjectRole.LEAD,
                    LocalDate.now(), new BigDecimal("20.00")));
            System.out.println("Demo data loaded. GET /api/employees and /api/projects");
        };
    }
}
