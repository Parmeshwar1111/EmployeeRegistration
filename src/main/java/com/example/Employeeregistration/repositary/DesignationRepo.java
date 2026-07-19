package com.example.Employeeregistration.repositary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Employeeregistration.entity.DesignationEntity;

public interface DesignationRepo extends JpaRepository<DesignationEntity, Long> {

    List<DesignationEntity> findByDepartmentDepartmentId(Long departmentId);

}