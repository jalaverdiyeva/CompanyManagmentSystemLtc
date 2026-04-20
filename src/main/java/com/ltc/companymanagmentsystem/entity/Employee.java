package com.ltc.companymanagmentsystem.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor


//- id
//- fullName
//- salary
//- department (ManyToOne)

public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String fullName;

    private Double salary;
    //
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id") // DB-də yaranacaq sütun adı
    private Department department;
}