package com.ltc.companymanagmentsystem.controller;

import com.ltc.companymanagmentsystem.dto.request.ApiDtoResponse;
import com.ltc.companymanagmentsystem.dto.request.DepartmentDtoRequest;
import com.ltc.companymanagmentsystem.dto.response.DepartmentDtoResponse;
import com.ltc.companymanagmentsystem.service.DepartmentService;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page; // DOĞRU IMPORT
import org.springframework.data.domain.Pageable; // DOĞRU IMPORT
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiDtoResponse<DepartmentDtoResponse>> create(@Valid @RequestBody DepartmentDtoRequest departmentRequestDto) {
        DepartmentDtoResponse departmentResponseDto = departmentService.create(departmentRequestDto);
        ApiDtoResponse<DepartmentDtoResponse> apiResponseDto = new ApiDtoResponse<>("Datalar muveffeqiyyetle yaradildi", departmentResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponseDto);
    }

    @GetMapping("/getAll")
    public ResponseEntity<Page<DepartmentDtoResponse>> getAll(
            @ParameterObject @PageableDefault(
                    size = 10, page = 0, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {

        Page<DepartmentDtoResponse> getAllDtos = departmentService.getAll(pageable);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(getAllDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentDtoResponse> getById(@PathVariable Long id) {
        DepartmentDtoResponse departmentResponseDto = departmentService.getById(id);
        return ResponseEntity.status(HttpStatus.OK).body(departmentResponseDto);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<DepartmentDtoResponse> updateById(@PathVariable Long id, @Valid @RequestBody DepartmentDtoRequest departmentRequestDto) {
        DepartmentDtoResponse departmentResponseDto = departmentService.updateById(id, departmentRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(departmentResponseDto);
    }
}