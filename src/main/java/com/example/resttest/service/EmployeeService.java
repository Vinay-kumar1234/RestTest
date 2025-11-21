package com.example.resttest.service;

import com.example.resttest.exception.NotFoundException;
import com.example.resttest.model.Employee;
import com.example.resttest.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee create(Employee employee) {
        employee.setId(null);
        return repository.save(employee);
    }

    public Employee update(Long id, Employee input) {
        Employee existing = repository.findById(id).orElseThrow(() -> new NotFoundException("employee_not_found"));
        existing.setName(input.getName());
        existing.setRole(input.getRole());
        existing.setEmail(input.getEmail());
        return repository.save(existing);
    }

    public Employee getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("employee_not_found"));
    }

    public List<Employee> list() {
        return repository.findAll();
    }

    public void delete(Long id) {
        if (repository.findById(id).isEmpty()) {
            throw new NotFoundException("employee_not_found");
        }
        repository.deleteById(id);
    }
}
