package com.example.ex1ss16.controller;
import com.example.ex1ss16.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class EmployeeController {

    @GetMapping("/api/v1/employees")
    public List<Employee> getAllEmployees() {

        return Arrays.asList(
                new Employee(1L, "Nguyễn Công Hưởng", 5000.0),
                new Employee(2L, "Phạm Tuấn Bình", 5000.0),
                new Employee(3L, "Nguyễn Văn A", 3000.0)
        );
    }
}
