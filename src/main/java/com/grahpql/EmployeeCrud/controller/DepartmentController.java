package com.grahpql.EmployeeCrud.controller;


import com.grahpql.EmployeeCrud.dto.DepartmentInput;
import com.grahpql.EmployeeCrud.entity.Department;
import com.grahpql.EmployeeCrud.service.DepartmentService;
import lombok.AllArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@AllArgsConstructor
public class DepartmentController {

    private DepartmentService departmentService;

    @MutationMapping
    public Department createDepartment(@Argument DepartmentInput input) {
       return  departmentService.createEmployee(input);
    }

    @QueryMapping
    public List<Department> getDepartments() {
        return departmentService.getAllDepartment();
    }
}
