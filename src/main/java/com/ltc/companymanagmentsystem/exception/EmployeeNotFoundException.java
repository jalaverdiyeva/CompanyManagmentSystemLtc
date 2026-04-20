package com.ltc.companymanagmentsystem.exception;

public class EmployeeNotFoundException extends RuntimeException {

    // Bu konstruktor mütləqdir! super(message) vasitəsilə mesajı yuxarı ötürür.
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
