package com.example.spring04.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring04.entity.Employee;
import com.example.spring04.projection.EmployeeProjection;
import com.example.spring04.repo.EmployeeRepo;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeRepo repo;

    @GetMapping("/{id}")
    public ResponseEntity<Employee> test1(@PathVariable Integer id) {
        return ResponseEntity.ok(repo.findById(id).orElse(null));
    }

    @GetMapping("/title/{key}")
    public ResponseEntity<List<EmployeeProjection>> test2(@PathVariable String key) {
        List<EmployeeProjection> sales = repo.searchByTitleStartingWith(key);
        return ResponseEntity.ok(sales);
    }
}
