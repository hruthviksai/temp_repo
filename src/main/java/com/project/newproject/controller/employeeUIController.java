package com.project.newproject.controller;

import com.project.newproject.entity.employeeEntity;
import com.project.newproject.service.employeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller



@RequestMapping("/ui/employees")
public class employeeUIController {
    @Autowired
    private employeeService service;

    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees", service.listEmployees());
        return "employees";
    }

    @GetMapping("/filter")
    public String filterByDate(@RequestParam LocalDate date, Model model) {
        model.addAttribute("employees", service.filterByDate(date));
        return "employees";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new employeeEntity());
        return "addEmployee";
    }

    @PostMapping("/add")
    public String addEmployee(@ModelAttribute employeeEntity employee) {
        service.addEmployee(employee);
        return "redirect:/ui/employees";
    }

}
