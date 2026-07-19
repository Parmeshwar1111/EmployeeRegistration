package com.example.Employeeregistration.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Employeeregistration.entity.DepartmentEntity;
import com.example.Employeeregistration.repositary.DepartmentRepo;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepo departmentRepo;

    // Get all departments
    public List<DepartmentEntity> getAllDepartments() {
        return departmentRepo.findAll();
    }

    // Save department
    public DepartmentEntity saveDepartment(DepartmentEntity department) {
        return departmentRepo.save(department);
    }
}