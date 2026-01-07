package com.mypack.service;

import com.mypack.EmployeeApplication;
import com.mypack.entity.Employee;
import com.mypack.exception.EmployeeNotFoundException;
import com.mypack.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public Employee saveEmployee(Employee e){
        return repository.save(e);
    }

    public List<Employee> getAllEmployees(){
        return repository.findAll();
    }

    public Employee getEmployeeById(Integer id){
        return repository.findById(id).
                orElseThrow(()->new EmployeeNotFoundException("employee not found with id: "+id));
    }


}
