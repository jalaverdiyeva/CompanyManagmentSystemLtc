package com.ltc.companymanagmentsystem.service.Impl;

import com.ltc.companymanagmentsystem.dto.request.EmployeeDtoRequest;
import com.ltc.companymanagmentsystem.dto.response.EmployeeDtoResponse;
import com.ltc.companymanagmentsystem.entity.Employee;
import com.ltc.companymanagmentsystem.exception.EmployeeNotFoundException;
import com.ltc.companymanagmentsystem.mapper.EmployeeMapper;
import com.ltc.companymanagmentsystem.repo.EmployeeRepository;
import com.ltc.companymanagmentsystem.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    // Lombok yerinə konstruktoru əllə yazırıq.
    // Bu, "Default constructor" və "Variable might not have been initialized" xətalarını 100% həll edir.
    public EmployeeServiceImpl(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Override
    @Transactional
    public EmployeeDtoResponse create(EmployeeDtoRequest employeeRequestDto) {
        Employee employee = employeeMapper.toEntity(employeeRequestDto);
        return employeeMapper.toDto(employeeRepository.save(employee));
    }

    @Override
    public EmployeeDtoResponse getById(Long id) {
        return employeeRepository.findById(id)
                .map(employeeMapper::toDto)
                .orElseThrow(() -> new EmployeeNotFoundException("İşçi tapılmadı: " + id));
    }

    @Override
    public Page<EmployeeDtoResponse> getAll(Pageable pageable) {
        return employeeRepository.findAll(pageable)
                .map(employeeMapper::toDto);
    }

    @Override
    @Transactional
    public EmployeeDtoResponse updateById(Long id, EmployeeDtoRequest employeeRequestDto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Yenilənəcək işçi tapılmadı: " + id));

        employeeMapper.updateEntity(employeeRequestDto, employee);
        return employeeMapper.toDto(employeeRepository.save(employee));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        // Müəlliminin Department üçün göstərdiyi yoxlama məntiqi
        if (!employeeRepository.existsById(id)) {
            throw new EmployeeNotFoundException("Silinəcək isci tapilmadi: " + id);
        }
        employeeRepository.deleteById(id);
    }

    /*
    *{id:1 name:IT employee[id, fullname, salary] -> shobeler
    *examples with 4 : id:1......id:4 with no employees -> employee[]
    * */
}