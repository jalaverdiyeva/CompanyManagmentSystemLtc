package com.ltc.companymanagmentsystem.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter

public class DepartmentDtoResponse {
    private Long id;
    private String name;
 //   private Double salary;
 //   private String departmentName;
    private List<EmployeeDtoResponse> employees;

    public void setEmployeesDto(List<EmployeeDtoResponse> list) {
    }
}
