package com.crudapp.service;

import com.crudapp.model.Employee;
import com.crudapp.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo repo;

    public List<Employee> getAllEmployees(){
        return repo.findAll();
    }

    public Employee getEmployeeByID(int id){
        return repo.findById(id).orElse(null);
    }

    public boolean updateEmployee(Employee emp){

        try{
            repo.save(emp);
            return true;
        }catch(Exception e){
            return false;
        }
    }

    public boolean addEmployee(Employee emp){
        try{
            repo.save(emp);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    public boolean deleteEmployeeById(int id){
        try{
            repo.deleteById(id);
            return true;
        }catch(Exception e){
            return false;
        }
    }

}
