package com.grahpql.EmployeeCrud.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Department {
    @Id
    private Integer id;

    private String name;
}
