package com.example.Employeeregistration.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Employeeregistration.entity.DesignationEntity;
import com.example.Employeeregistration.repositary.DesignationRepo;

@Service
public class DesignationService {

    @Autowired
    private DesignationRepo designationRepo;

    // Get all designations
    public List<DesignationEntity> getAllDesignations() {
        return designationRepo.findAll();
    }

    // Save designation
    public DesignationEntity saveDesignation(DesignationEntity designation) {
        return designationRepo.save(designation);
    }

    // Get designations by department
    public List<DesignationEntity> getDesignationByDepartment(Long departmentId) {
        return designationRepo.findByDepartmentDepartmentId(departmentId);
    }
}