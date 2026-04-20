package com.ltc.companymanagmentsystem.service.Impl;

import com.ltc.companymanagmentsystem.dto.request.DepartmentDtoRequest;
import com.ltc.companymanagmentsystem.dto.response.DepartmentDtoResponse;
import com.ltc.companymanagmentsystem.entity.Department;
import com.ltc.companymanagmentsystem.exception.DepartmentNotFoundException;
import com.ltc.companymanagmentsystem.mapper.DepartmentMapper;
import com.ltc.companymanagmentsystem.mapper.EmployeeMapper;
import com.ltc.companymanagmentsystem.repo.DepartmentRepository;
import com.ltc.companymanagmentsystem.service.DepartmentService;
import org.springframework.data.domain.Page; // DOĞRU IMPORT
import org.springframework.data.domain.Pageable; // DOĞRU IMPORT
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;
    private final EmployeeMapper employeeMapper;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository,
                                 DepartmentMapper departmentMapper,
                                 EmployeeMapper employeeMapper) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;
        this.employeeMapper = employeeMapper;
    }

    @Override
    @Transactional
    public DepartmentDtoResponse create(DepartmentDtoRequest departmentRequestDto) {
        // Səhv olan dəyişən adını düzəltdik (departmentDtoRequest -> departmentRequestDto)
        Department department = departmentMapper.toEntity(departmentRequestDto);
        Department savedDepartment = departmentRepository.save(department);
        return departmentMapper.toDto(savedDepartment);
    }

    @Override
    public DepartmentDtoResponse getById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException("Bele bir department yoxdur: " + id));

        DepartmentDtoResponse responseDto = departmentMapper.toDto(department);

        if (department.getEmployees() != null) {
            responseDto.setEmployeesDto(department.getEmployees()
                    .stream()
                    .map(employeeMapper::toDto)
                    .toList());
        }
        return responseDto;
    }

    @Override
    public Page<DepartmentDtoResponse> getAll(Pageable pageable) {
        // Spring Data Pageable istifadə edərək hamısını gətiririk
        return departmentRepository.findAll(pageable)
                .map(department -> {
                    DepartmentDtoResponse responseDto = departmentMapper.toDto(department);
                    if (department.getEmployees() != null) {
                        responseDto.setEmployeesDto(department.getEmployees()
                                .stream()
                                .map(employeeMapper::toDto)
                                .toList());
                    }
                    return responseDto;
                });
    }

    @Override
    @Transactional
    public DepartmentDtoResponse updateById(Long id, DepartmentDtoRequest departmentRequestDto) {
        Department existingDepartment = departmentRepository.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException("Yenilənəcək departament tapılmadı: " + id));

        departmentMapper.updateEntity(departmentRequestDto, existingDepartment);
        return departmentMapper.toDto(departmentRepository.save(existingDepartment));
    }

    @Override
    @Transactional
    public void deleteById(Long id) { // long yox, Long (Interface ilə eyni olmalıdır)
        if (!departmentRepository.existsById(id)) {
            throw new DepartmentNotFoundException("Silinəcək departament tapılmadı: " + id);
        }
        departmentRepository.deleteById(id);
    }
}