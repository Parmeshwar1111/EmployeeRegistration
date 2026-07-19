package com.example.Employeeregistration.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Employeeregistration.entity.DesignationEntity;
import com.example.Employeeregistration.services.DesignationService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/designations")
public class DesignationController {

    @Autowired
    private DesignationService designationService;

    // Get all designations
    @GetMapping
    public List<DesignationEntity> getAllDesignations() {
        return designationService.getAllDesignations();
    }

    // Add new designation
    @PostMapping
    public DesignationEntity saveDesignation(@RequestBody DesignationEntity designation) {
        return designationService.saveDesignation(designation);
    }

    // Get designations by department
    @GetMapping("/department/{departmentId}")
    public List<DesignationEntity> getDesignationByDepartment(
            @PathVariable("departmentId") Long departmentId) {

        return designationService.getDesignationByDepartment(departmentId);
    }
}