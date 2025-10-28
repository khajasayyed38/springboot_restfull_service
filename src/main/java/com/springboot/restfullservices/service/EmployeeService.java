package com.springboot.restfullservices.service;

import com.springboot.restfullservices.entity.Employee;

import java.util.List;

public interface EmployeeService {

    //get all employee
    public List<Employee> getAllEmployee();
    //save create employee
    public Employee createEmployee(Employee employee);

    //update employee
    public Employee updateEmployee(long id,Employee employeeDetails);

    //get employee by id
    public Employee getById(long id);

    //delete employee by id
    public Employee deleteEmployee(long id);
}
