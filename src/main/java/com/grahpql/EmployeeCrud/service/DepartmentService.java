package com.grahpql.EmployeeCrud.service;


import com.grahpql.EmployeeCrud.dto.DepartmentInput;
import com.grahpql.EmployeeCrud.dto.EmployeeInput;
import com.grahpql.EmployeeCrud.entity.Department;
import com.grahpql.EmployeeCrud.entity.Employee;
import com.grahpql.EmployeeCrud.repository.DepartmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DepartmentService {
    private DepartmentRepository departmentRepository;
    public Department createEmployee(DepartmentInput input) {

        Department dep = new Department();
        dep.setId(input.getId());

        dep.setName(input.getName());

        return departmentRepository.save(dep);
    }

    public List<Department>  getAllDepartment() {
        return departmentRepository.findAll();
    }
}
