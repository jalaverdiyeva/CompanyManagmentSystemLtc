package com.ltc.companymanagmentsystem.mapper;

import com.ltc.companymanagmentsystem.dto.request.EmployeeDtoRequest;
import com.ltc.companymanagmentsystem.dto.response.EmployeeDtoResponse;
import com.ltc.companymanagmentsystem.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    // 1. departmentId (Long) -> department.id (Entity)
    @Mapping(source = "departmentId", target = "department.id")
    Employee toEntity(EmployeeDtoRequest employeeRequestDto);

    // 2. department.name (Entity) -> departmentName (DTO)
    @Mapping(source = "department.name", target = "departmentName")
    EmployeeDtoResponse toDto(Employee employee);

    // 3. Update zamanı həm ID-ni ignore edirik, həm də departmentId-ni yeniləyirik
    @Mapping(target = "id", ignore = true)
    @Mapping(source = "departmentId", target = "department.id")
    void updateEntity(EmployeeDtoRequest employeeRequestDto, @MappingTarget Employee employee);
}
