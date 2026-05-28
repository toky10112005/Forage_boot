package com.example.Forage.service;

import com.example.Forage.repository.EmployeeRepository;
import com.example.Forage.model.EmployeeModel;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeeModel> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public EmployeeModel createEmployee(EmployeeModel employee) {
        return employeeRepository.save(employee);
    }

    public EmployeeModel findByUsername(String username) {
        List<EmployeeModel> employees = employeeRepository.findAll();
        for (EmployeeModel e : employees) {
            if (e.getNom().equals(username)) {
                return e;
            }
        }
        return null;
    }
    
}
