package com.project.newproject.service;

import com.project.newproject.entity.employeeEntity;
import com.project.newproject.repository.employeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class employeeService {
    @Autowired
    private employeeRepository repository;

    public employeeEntity addEmployee(employeeEntity employee) {
        return repository.save(employee);
    }

    public List<employeeEntity> listEmployees() {
        return repository.findAll();
    }

    public List<employeeEntity> filterByDate(LocalDate date) {
        return repository.findByJoiningDate(date);
    }

    public employeeEntity updateEmployee(Long id, employeeEntity updated) {
        employeeEntity emp = repository.findById(id).orElseThrow();
        emp.setName(updated.getName());
        emp.setEmail(updated.getEmail());
        emp.setDepartment(updated.getDepartment());
        emp.setRole(updated.getRole());
        emp.setJoiningDate(updated.getJoiningDate());
        return repository.save(emp);
    }

    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
}

