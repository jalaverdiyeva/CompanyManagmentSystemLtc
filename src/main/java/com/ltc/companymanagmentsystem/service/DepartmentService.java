package com.ltc.companymanagmentsystem.service;


import com.ltc.companymanagmentsystem.dto.request.DepartmentDtoRequest;
import com.ltc.companymanagmentsystem.dto.response.DepartmentDtoResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page; // DOĞRU IMPORT
import org.springframework.data.domain.Pageable; // DOĞRU IMPORT

public interface DepartmentService { // abstract class yox, INTERFACE

    DepartmentDtoResponse getById(Long id);

    DepartmentDtoResponse updateById(Long id, @Valid DepartmentDtoRequest departmentRequestDto);

    Page<DepartmentDtoResponse> getAll(Pageable pageable); // Page tipini dəqiqləşdirdik

    DepartmentDtoResponse create(@Valid DepartmentDtoRequest departmentRequestDto);

    void deleteById(Long id); // Bunu da əlavə et ki, Impl-da xəta verməsin
}
