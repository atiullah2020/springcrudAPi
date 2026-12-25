package com.nic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.model.Employee;
import com.nic.model.ResourceNotFoundException;
import com.nic.repositry.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // Create
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Read All
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Read By ID
    public Employee getEmployeeById(Long id) {
    	 return repository.findById(id)
    	            .orElseThrow(() ->
    	                new ResourceNotFoundException(
    	                    "Employee not found with id: " + id
    	                )
    	            );
    }

    // Update
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existing = repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Employee not found"));

        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        existing.setSalary(employee.getSalary());

        return repository.save(existing);
    }

    // Delete
    public void deleteEmployee(Long id) {

        if (!repository.existsById(id)) {
            throw new RuntimeException("Employee not found");
        }

        repository.deleteById(id);
    }
}
