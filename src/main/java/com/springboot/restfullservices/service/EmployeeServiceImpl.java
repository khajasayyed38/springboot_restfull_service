package com.springboot.restfullservices.service;

import com.springboot.restfullservices.entity.Employee;
import com.springboot.restfullservices.exception.ResourceNotFoundException;
import com.springboot.restfullservices.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(long id, Employee employeeDetails) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("the id is not found" + id));
        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmailId(employeeDetails.getEmailId());
        return employeeRepository.save(employee);
    }

    @Override
    public Employee getById(long id) {
        return employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("the id is not found" + id));

    }

    @Override
    public Employee deleteEmployee(long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("the id is not found" + id));
        employeeRepository.delete(employee);
        return employee;
    }
}
