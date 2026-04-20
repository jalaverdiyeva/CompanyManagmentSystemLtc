package com.ltc.companymanagmentsystem.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor


public class EmployeeDtoResponse {
    private Long id;
    private String fullName;
    private Double salary;
    private String departmentName; // Bu ad mapper-dəki target ilə eyni olmalıdır!
}
