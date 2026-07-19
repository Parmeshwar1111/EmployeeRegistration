package com.example.Employeeregistration.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "department")
public class DepartmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long departmentId;

    private String departmentName;

//    @OneToMany(mappedBy = "department")
//    @JsonIgnore
//    private List<EmployeeEntity> employees;

//    @OneToMany(mappedBy = "department")
//   @JsonIgnore
//    private List<DesignationEntity> designations;

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

//    public List<EmployeeEntity> getEmployees() {
//        return employees;
//    }
//
//    public void setEmployees(List<EmployeeEntity> employees) {
//        this.employees = employees;
//    }

//    public List<DesignationEntity> getDesignations() {
//        return designations;
//    }
//
//    public void setDesignations(List<DesignationEntity> designations) {
//        this.designations = designations;
//    }
}