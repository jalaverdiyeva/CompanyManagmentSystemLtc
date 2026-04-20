package com.ltc.companymanagmentsystem.mapper;

import com.ltc.companymanagmentsystem.dto.request.DepartmentDtoRequest;
import com.ltc.companymanagmentsystem.dto.response.DepartmentDtoResponse;
import com.ltc.companymanagmentsystem.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

// uses = {EmployeeMapper.class} hissəsi vacibdir ki,
// departamentin içindəki işçiləri avtomatik tanıya bilsin (lazım olarsa).
@Mapper(componentModel = "spring", uses = {EmployeeMapper.class})
public interface DepartmentMapper {

    // Request-dən Entity-yə (Yaratmaq üçün)
    Department toEntity(DepartmentDtoRequest departmentRequestDto);

    // Entity-dən Response-a (Göstərmək üçün)
    DepartmentDtoResponse toDto(Department department);

    // Update zamanı (Mövcud obyekti yeniləmək üçün)
    // Sənin servisində "updateEntity" çağırıldığı üçün adı belə saxlayırıq:
    void updateEntity(DepartmentDtoRequest departmentRequestDto, @MappingTarget Department department);
}