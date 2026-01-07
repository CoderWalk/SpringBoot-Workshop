package com.mypack.controller;

import com.mypack.entity.Employee;
import com.mypack.exception.EmployeeNotFoundException;
import com.mypack.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

    @Autowired
    private EmployeeService service;


    //http:localhost:8081/emp
    @PostMapping
    public Employee saveEmployee(@RequestBody Employee e){
        return service.saveEmployee(e);
    }

    //http:localhost:8081/emp
    @GetMapping
    public List<Employee> getAllEmployees(){
        return service.getAllEmployees();
    }

    //http:localhost:8081/emp/2
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Integer id){
        return service.getEmployeeById(id);
    }
}
