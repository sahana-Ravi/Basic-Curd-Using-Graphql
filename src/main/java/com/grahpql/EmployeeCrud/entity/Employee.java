package com.grahpql.EmployeeCrud.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private Double salary;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}
