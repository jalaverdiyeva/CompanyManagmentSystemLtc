package com.ltc.companymanagmentsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDtoRequest{

    @NotBlank(message = "Department adı boş ola bilməz!")
    @Size(min = 2, max = 250, message = "Ad 2 ilə 250 simvol arasında olmalıdır")
    private String name; // ID yox, Name olmalıdır
}