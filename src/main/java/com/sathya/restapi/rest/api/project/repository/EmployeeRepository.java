package com.sathya.restapi.rest.api.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.sathya.restapi.rest.api.project.models.EmployeeModel;

import lombok.Setter;

@Repository

public interface EmployeeRepository extends JpaRepository<EmployeeModel, Long> {
    // CRUD operations come from JpaRepository
	
}
