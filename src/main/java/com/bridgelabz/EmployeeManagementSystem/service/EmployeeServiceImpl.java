package com.bridgelabz.EmployeeManagementSystem.service;

import com.bridgelabz.EmployeeManagementSystem.exception.EmployeeNotFoundException;
import com.bridgelabz.EmployeeManagementSystem.model.Employee;
import com.bridgelabz.EmployeeManagementSystem.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    @Autowired
   private  EmployeeRepository employeeRepository;

    @Override
    public Employee addEmployee(Employee emp) {
         return  employeeRepository.save(emp);
    }

    @Override
    public Employee getEmployeeById(Long id)  {
        return employeeRepository.findById(id).orElseThrow(()->new EmployeeNotFoundException("Employee "+id+" was not found"));

    }

    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee updateEmployee(Long id, Employee emp) {
        Employee e=employeeRepository.findById(id).orElseThrow(()->new EmployeeNotFoundException("Employee not found"+id));
        e.setName(emp.getName());
        e.setDepartment(emp.getDepartment());
        e.setEmail(emp.getEmail());
        e.setSalary(emp.getSalary());
        e.setPhone(emp.getPhone());
        employeeRepository.save(e);

        return e;
    }

    @Override
    public void deleteEmployee(Long id){
       Employee e=employeeRepository.findById(id).orElseThrow(()->new EmployeeNotFoundException("Employee with id "+id+" was not found"));

        employeeRepository.delete(e);
    }
}

