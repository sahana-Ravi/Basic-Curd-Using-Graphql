package com.grahpql.EmployeeCrud.controller;

import com.grahpql.EmployeeCrud.dto.EmployeeInput;
import com.grahpql.EmployeeCrud.entity.Employee;
import com.grahpql.EmployeeCrud.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @QueryMapping
    public List<Employee> getEmployees() {
        return employeeService.getEmployees();
    }

    @QueryMapping
    public Employee getEmployee(@Argument UUID id) {
        return employeeService.getEmployee(id);
    }

    @QueryMapping
    public List<Employee> getEmployeesByDepartment(
            @Argument Integer departmentId) {

        return employeeService.getEmployeesByDepartment(departmentId);
    }

    @MutationMapping
    public Employee createEmployee(
            @Argument EmployeeInput input) {

        return employeeService.createEmployee(input);
    }

    @MutationMapping
    public Employee updateEmployee(
            @Argument UUID id,
            @Argument EmployeeInput input) {

        return employeeService.updateEmployee(id, input);
    }

    @MutationMapping
    public String deleteEmployee(
            @Argument UUID id) {

        return employeeService.deleteEmployee(id);
    }

}