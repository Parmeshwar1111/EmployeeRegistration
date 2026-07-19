package com.example.Employeeregistration.services;

import java.util.List;

import java.lang.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Employeeregistration.entity.EmployeeEntity;
import com.example.Employeeregistration.repositary.EmployeeRepo;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    // Save Employee
    public EmployeeEntity saveEmployee(EmployeeEntity employee) {
        return employeeRepo.save(employee);
    }
    public List<EmployeeEntity> getAllEmployees() {
        return employeeRepo.findAll();
    }


    public EmployeeEntity getEmployeeById(Long id) {
    	EmployeeEntity abc=employeeRepo.findById(id).orElse(null);
        return abc;
    }
    public EmployeeEntity updateEmployee(Long id, EmployeeEntity employee) {

        EmployeeEntity existingEmployee = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existingEmployee.setFirstName(employee.getFirstName());
        existingEmployee.setMiddleName(employee.getMiddleName());
        existingEmployee.setLastName(employee.getLastName());
        existingEmployee.setGender(employee.getGender());
        existingEmployee.setDateOfBirth(employee.getDateOfBirth());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setMobileNumber(employee.getMobileNumber());
        existingEmployee.setAlternateContactNumber(employee.getAlternateContactNumber());
        existingEmployee.setCurrentAddress(employee.getCurrentAddress());
        existingEmployee.setCity(employee.getCity());
        existingEmployee.setState(employee.getState());
        existingEmployee.setCountry(employee.getCountry());
        existingEmployee.setPincode(employee.getPincode());
        existingEmployee.setUsername(employee.getUsername());
        existingEmployee.setPassword(employee.getPassword());

        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setDesignation(employee.getDesignation());

        return employeeRepo.save(existingEmployee);
    }
    public void deleteEmployee(Long id){


        if(employeeRepo.existsById(id)){


            employeeRepo.deleteById(id);


        }
        else{

            throw new RuntimeException(
                "Employee not found with id : "+id
            );

        }


    }
}