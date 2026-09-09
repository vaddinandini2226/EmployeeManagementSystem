package com.bridgelabz.EmployeeManagementSystem.service;

import com.bridgelabz.EmployeeManagementSystem.exception.EmployeeNotFoundException;
import com.bridgelabz.EmployeeManagementSystem.model.Employee;

import java.util.List;

public interface EmployeeService {
    Employee addEmployee(Employee emp);
    Employee getEmployeeById(Long id);
    List<Employee> getAllEmployee();
    Employee updateEmployee(Long id,Employee emp);
    void deleteEmployee(Long id) ;
}
