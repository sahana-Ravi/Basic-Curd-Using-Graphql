package com.grahpql.EmployeeCrud.dto;


import lombok.Data;

@Data
public class EmployeeInput {

    private String name;

    private Double salary;

    private Integer departmentId;

}
