package com.Oranium.EmployeeCrud.service;

import com.Oranium.EmployeeCrud.entity.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> findAll();

    Employee findById(int id);
}
