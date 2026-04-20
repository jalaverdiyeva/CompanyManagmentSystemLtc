package com.ltc.companymanagmentsystem.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List; // 1. Bu importun olduğundan əmin ol

@Entity
@Getter
@Setter
@NoArgsConstructor

//- id
//- name
//- employees (OneToMany)

public class Department {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//
//    private Long id;
//
//    private String name;
//
//    // 2. Tip mütləq List<Employee> olmalıdır, sadəcə Employee yox!
//
//    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, orphanRemoval = true)
//    @JoinColumn(name="department_id")
//
//    private List<Employee> employees = new ArrayList<>();


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // @JoinColumn-u SİL! mappedBy artıq əlaqənin Employee tərəfindən idarə olunduğunu deyir.
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Employee> employees = new ArrayList<>();
}