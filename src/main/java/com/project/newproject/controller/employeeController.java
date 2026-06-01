package com.project.newproject.controller;

import com.project.newproject.entity.employeeEntity;
import com.project.newproject.service.employeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class employeeController {
    @Autowired
    private employeeService service;

    @PostMapping
    public employeeEntity addEmployee(@RequestBody employeeEntity employee) {
        return service.addEmployee(employee);
    }

    @GetMapping
    public List<employeeEntity> listEmployees() {
        return service.listEmployees();
    }

    @GetMapping("/filter")
    public List<employeeEntity> filterByDate(@RequestParam LocalDate date) {
        return service.filterByDate(date);
    }

    @PutMapping("/{id}")
    public employeeEntity updateEmployee(@PathVariable Long id, @RequestBody employeeEntity employee) {
        return service.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "Employee deleted successfully!";
    }

}
