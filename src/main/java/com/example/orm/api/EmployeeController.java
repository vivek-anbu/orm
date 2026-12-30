package com.example.orm.api;

import com.example.orm.repo.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeRepository employees;

    public EmployeeController(EmployeeRepository employees) {
        this.employees = employees;
    }

    @GetMapping
    public List<Map<String, Object>> all() {
        return employees.findAll().stream().map(e -> Map.<String, Object>of("id", e.getId(), "name", e.getFullName(), "email", e.getEmail(), "department", e.getDepartment().getName())).toList();
    }
}
