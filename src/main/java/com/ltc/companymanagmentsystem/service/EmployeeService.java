package com.ltc.companymanagmentsystem.service;

import com.ltc.companymanagmentsystem.dto.request.EmployeeDtoRequest;
import com.ltc.companymanagmentsystem.dto.response.EmployeeDtoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {

    EmployeeDtoResponse create(EmployeeDtoRequest employeeRequestDto);

    EmployeeDtoResponse getById(Long id);

    Page<EmployeeDtoResponse> getAll(Pageable pageable);

    EmployeeDtoResponse updateById(Long id, EmployeeDtoRequest employeeRequestDto);

    void deleteById(Long id);
}