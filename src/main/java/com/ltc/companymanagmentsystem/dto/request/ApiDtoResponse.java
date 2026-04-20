package com.ltc.companymanagmentsystem.dto.request; // Paket adını yoxla (adətən response olur)

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor // BU ANNOTASİYA VACİBDİR
public class ApiDtoResponse<T> {
    private String message;
    private T data;
}