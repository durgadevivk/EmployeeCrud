package com.Oranium.EmployeeCrud.dao;

import com.Oranium.EmployeeCrud.entity.Employee;

import java.util.List;

public interface EmployeeDao {
    List<Employee> findAll();

    Employee findById(Integer id);
}
