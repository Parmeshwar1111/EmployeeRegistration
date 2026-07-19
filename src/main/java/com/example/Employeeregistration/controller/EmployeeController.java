package com.example.Employeeregistration.controller;

import java.util.List;
import java.lang.Long;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.example.Employeeregistration.entity.EmployeeEntity;
import com.example.Employeeregistration.services.EmployeeService;


@Controller
@RequestMapping("/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/register")
    @ResponseBody
    public EmployeeEntity registerEmployee(@RequestBody EmployeeEntity employee) {
        return employeeService.saveEmployee(employee);
    }
    @ResponseBody
    @GetMapping("/getAllEmployee")
    public List<EmployeeEntity> getAllEmployees() {
        return employeeService.getAllEmployees();
    }


    @GetMapping("/{id}")
    @ResponseBody
    public EmployeeEntity getEmployeeById(@PathVariable("id") Long id) {
        return employeeService.getEmployeeById(id);
    }
    
    @PutMapping("/{id}")
    public EmployeeEntity updateEmployee(@PathVariable("id") Long id,
                                         @RequestBody EmployeeEntity employee) {
        return employeeService.updateEmployee(id, employee);
    }
    

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable("id") Long id
    ){ employeeService.deleteEmployee(id);
     return ResponseEntity.ok(
            "Employee deleted successfully"
        );


    }
   
}