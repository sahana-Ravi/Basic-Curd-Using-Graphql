package com.grahpql.EmployeeCrud.service;

import com.grahpql.EmployeeCrud.dto.EmployeeInput;
import com.grahpql.EmployeeCrud.entity.Department;
import com.grahpql.EmployeeCrud.entity.Employee;
import com.grahpql.EmployeeCrud.repository.DepartmentRepository;
import com.grahpql.EmployeeCrud.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    DepartmentRepository departmentRepository;

    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployee(UUID id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public List<Employee> getEmployeesByDepartment(Integer departmentId) {
        return employeeRepository.findByDepartmentId(departmentId);
    }

    public Employee createEmployee(EmployeeInput input) {

        Department department =
                departmentRepository.findById(input.getDepartmentId())
                        .orElseThrow();

        Employee employee = new Employee();

        employee.setName(input.getName());
        employee.setSalary(input.getSalary());
        employee.setDepartment(department);

        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(UUID id, EmployeeInput input) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElseThrow();

        Department department =
                departmentRepository.findById(input.getDepartmentId())
                        .orElseThrow();

        employee.setName(input.getName());
        employee.setSalary(input.getSalary());
        employee.setDepartment(department);

        return employeeRepository.save(employee);
    }

    public String deleteEmployee(UUID id) {

        employeeRepository.deleteById(id);

        return "Employee Deleted";
    }

}