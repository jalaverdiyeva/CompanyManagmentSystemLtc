package com.ltc.companymanagmentsystem.exception;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponseDto {

    private String message;
    private int statusCode;

    // Xətanın baş verdiyi vaxtı qeyd etmək üçün
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}
