package com.example.employee;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class EmployeeService {
    private final Map<Long, Employee> employeeMap = new HashMap<>();
    private Long nextId = 1L; // Biến sinh ID tự động

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeMap.values());
    }

    public Employee getEmployeeById(Long id) {
        return employeeMap.get(id);
    }

    public Employee addEmployee(Employee employee) {
        employee.setId(nextId++); // Tự gán ID
        employeeMap.put(employee.getId(), employee);
        return employee;
    }

    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        Employee existing = employeeMap.get(id);
        if (existing != null) {
            existing.setName(updatedEmployee.getName());
            existing.setEmail(updatedEmployee.getEmail());
            existing.setLocation(updatedEmployee.getLocation());
        }
        return existing;
    }

    public void deleteEmployee(Long id) {
        employeeMap.remove(id);
    }
}
