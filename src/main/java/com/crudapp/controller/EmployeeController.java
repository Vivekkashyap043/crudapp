package com.crudapp.controller;

import com.crudapp.model.Employee;
import com.crudapp.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeService service;

    //get the all employee data
    @GetMapping("/employees")
    public List<Employee> getEmployees(){
        return service.getAllEmployees();
    }

    //get Employee by id
    @GetMapping("/employee/{id}")
    public Employee getEmployee(@PathVariable int id){
        return service.getEmployeeByID(id);
    }

    //add employee
    @PostMapping("/employee")
    public boolean addEmp(@RequestBody Employee emp){
        return service.addEmployee(emp);
    }

    //update employee
    @PutMapping("/employee")
    public boolean updateEmp(@RequestBody Employee emp){
        return service.updateEmployee(emp);
    }

    //delete employee

    @DeleteMapping("/employee/{id}")
    public boolean deleteEmp(@PathVariable int id){
        return service.deleteEmployeeById(id);
    }
}
