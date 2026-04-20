package com.ltc.companymanagmentsystem.controller;


import com.ltc.companymanagmentsystem.dto.request.EmployeeDtoRequest;
import com.ltc.companymanagmentsystem.dto.response.EmployeeDtoResponse;
import com.ltc.companymanagmentsystem.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor // Konstruktoru avtomatik yaradır
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/create")
    public ResponseEntity<EmployeeDtoResponse> create(@Valid @RequestBody EmployeeDtoRequest employeeRequestDto) {
        // İşçi yaratmaq üçün servisi çağırırıq
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.create(employeeRequestDto));
    }

    @GetMapping("/getAll")
    public ResponseEntity<Page<EmployeeDtoResponse>> getAll(
            @ParameterObject @PageableDefault(
                    size = 10,
                    page = 0,
                    sort = "id",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        // Müəlliminin Department-də yazdığı eyni Pageable məntiqi
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDtoResponse> getById(@PathVariable Long id) {
        // İd-yə görə işçini gətiririk
        return ResponseEntity.ok(employeeService.getById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EmployeeDtoResponse> updateById(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDtoRequest employeeRequestDto) {

        // Mövcud işçini yeniləyirik
        return ResponseEntity.ok(employeeService.updateById(id, employeeRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        // İşçini silirik
        employeeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
