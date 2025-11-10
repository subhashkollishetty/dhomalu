package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    public String deleteEmployee(Long id) {
        repository.deleteById(id);
        return "Employee removed " + id;
    }

    public Employee updateEmployee(Employee employee) {
        Employee existing = repository.findById(employee.getId()).orElse(null);
        if (existing != null) {
            existing.setName(employee.getName());
            existing.setSalary(employee.getSalary());
            return repository.save(existing);
        }
        return null;
    }
}
