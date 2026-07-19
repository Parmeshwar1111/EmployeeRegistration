package com.example.Employeeregistration.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Employeeregistration.entity.DepartmentEntity;
import com.example.Employeeregistration.services.DepartmentService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/departments")
public class DepartmemtController {

    @Autowired
    private DepartmentService departmentService;

    // Get all departments
    @GetMapping
    public List<DepartmentEntity> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    // Add new department
    @PostMapping
    public DepartmentEntity saveDepartment(@RequestBody DepartmentEntity department) {
        return departmentService.saveDepartment(department);
    }
}