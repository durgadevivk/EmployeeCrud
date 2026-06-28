package com.Oranium.EmployeeCrud.rest;

import com.Oranium.EmployeeCrud.dao.EmployeeDao;
import com.Oranium.EmployeeCrud.entity.Employee;
import com.Oranium.EmployeeCrud.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    private EmployeeService employeeService;

    @Autowired
    public EmployeeController( EmployeeService employeeService) {

        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public List<Employee> getDetails() {
        List<Employee> emp = employeeService.findAll();
        return emp;
    }

    @GetMapping("/employees/{empId}")
    public Employee getDetails(@PathVariable int empId) {
        Employee e =  employeeService.findById(empId);
    if(e==null)
{
    throw new EmpNotFoundException(String.valueOf(empId));
}
        return e;
    }
}
