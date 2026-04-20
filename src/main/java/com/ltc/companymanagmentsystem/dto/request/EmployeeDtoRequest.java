package com.ltc.companymanagmentsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDtoRequest {

    @NotBlank(message = "Ad və soyad boş ola bilməz")
    @Size(min = 3, max = 100, message = "Ad 3 ilə 100 simvol arasında olmalıdır")
    private String fullName;

    @NotNull(message = "Maaş daxil edilməlidir")
    @Positive(message = "Maaş müsbət rəqəm olmalıdır")
    private Double salary;

    @NotNull(message = "Department ID-si mütləqdir")
    private Long departmentId; // Mapper-də department.id-yə bağlanacaq sahə
}