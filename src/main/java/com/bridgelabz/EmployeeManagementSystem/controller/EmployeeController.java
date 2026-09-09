package com.bridgelabz.EmployeeManagementSystem.controller;

import com.bridgelabz.EmployeeManagementSystem.model.Employee;
import com.bridgelabz.EmployeeManagementSystem.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/add")
    public Employee addEmployee(@Valid  @RequestBody Employee e)
    {
        return employeeService.addEmployee(e);
    }


    @GetMapping("/getById/{id}")
    public Employee getById(@PathVariable("id") Long id)
    {
       return employeeService.getEmployeeById(id);
    }

    @GetMapping("/getAll")
    public List<Employee> getAllEmployees()
    {
        return employeeService.getAllEmployee();
    }


    @PutMapping("/update/{id}")
    public Employee updateEmployee( @PathVariable("id") Long id, @RequestBody Employee e)
    {
        return employeeService.updateEmployee(id,e);
    }


    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable   Long  id)
    {
        employeeService.deleteEmployee(id);
        return "Employee deleted Successfully";
    }
}
