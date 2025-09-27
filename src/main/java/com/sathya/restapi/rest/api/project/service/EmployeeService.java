package com.sathya.restapi.rest.api.project.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sathya.restapi.rest.api.project.RestApiProjectApplication;
import com.sathya.restapi.rest.api.project.exception.EmployeeNotFoundException;
import com.sathya.restapi.rest.api.project.exception.IllegaldepartmentArgumentException;
import com.sathya.restapi.rest.api.project.models.EmployeeModel;
import com.sathya.restapi.rest.api.project.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final RestApiProjectApplication restApiProjectApplication;

    @Autowired
    EmployeeRepository employeeRepository;

    EmployeeService(RestApiProjectApplication restApiProjectApplication) {
        this.restApiProjectApplication = restApiProjectApplication;
    }

    public EmployeeModel saveEmployeeData(EmployeeModel employee) {

        // 1. Department validation
        String department = employee.getDepartment().trim().toLowerCase();
        if (department.equals("hr") || department.equals("dev") || department.equals("test")) {
            employee.setDepartment(department.substring(0, 1).toUpperCase() + department.substring(1));
        } else {
            throw new IllegaldepartmentArgumentException("Only HR, Dev, or Test is allowed");
        }

        // 2. Gender validation
        String gender = employee.getGender().trim();
//        if (gender.equalsIgnoreCase("Male")) {
//            employee.setGender("M");
//        } else if (gender.equalsIgnoreCase("Female")) {
//            employee.setGender("F");
//        } else {
//            throw new InvalidGenderException("Invalid gender. Only 'M' or 'F' are accepted.");
//        }

        // 3. Salary calculation
        double salary = employee.getSalary();
        double pf = salary * 0.05;
        double totalSalary;

        if (salary > 30000) {
            double bonus = salary * 0.10;
            double tax = salary * 0.30;
            totalSalary = salary + bonus - pf - tax;
        } else {
            totalSalary = salary - pf;
        }
        employee.setSalary(totalSalary);

        // 4. Name validation
//        String name = employee.getName().trim();
//        if (!name.isEmpty()) {
//            employee.setName(name.toUpperCase());
//        } else {
//            throw new InvalidNameException("Name cannot be empty");
//        }

        return employeeRepository.save(employee);
    }

    // Fetching all Employees
    public List<EmployeeModel> getAllEmployee() {
        return employeeRepository.findAll();
    }

    // Fetching Employee Using Id
    public EmployeeModel getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with id " + id + " not found"));
    }

    // Deleting Employee Using ID
    public void deleteEmployeeById(Long id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
        } else {
            throw new EmployeeNotFoundException("Employee with id " + id + " not found");
        }
    }

    // Updating Employee Using Id
    public EmployeeModel updateEmployeeById(Long id, EmployeeModel employee) {
        EmployeeModel existingEmp = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with id " + id + " not found"));

        existingEmp.setName(employee.getName());
        existingEmp.setDepartment(employee.getDepartment());
        existingEmp.setGender(employee.getGender());
        existingEmp.setSalary(employee.getSalary());

        return employeeRepository.save(existingEmp);
    }

    public EmployeeModel updateSpecificEmployeeById(Long id, Map<String, Object> updatedDetails) {
        EmployeeModel existingEmp = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with id " + id + " not found"));

        updatedDetails.forEach((k, v) -> {
            switch (k) {
                case "name":
                    existingEmp.setName((String) v);
                    break;
                case "salary":
                    existingEmp.setSalary((Double) v);
                    break;
                case "gender":
                    existingEmp.setGender((String) v);
                    break;
                case "department":
                    existingEmp.setDepartment((String) v);
                    break;
                default:
                    throw new IllegaldepartmentArgumentException("Invalid update key: " + k);
            }
        });
        return employeeRepository.save(existingEmp);
    }

    public List<EmployeeModel> addBulkEmployee(List<EmployeeModel> employees) {
        return employeeRepository.saveAll(employees);
    }

    public long getAllEmployeesCount() {
        return employeeRepository.count();
    }

    public void deleteAllEmployee() {
        employeeRepository.deleteAll();
    }
}
