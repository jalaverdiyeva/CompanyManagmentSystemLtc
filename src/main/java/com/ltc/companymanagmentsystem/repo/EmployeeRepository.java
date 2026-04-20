package com.ltc.companymanagmentsystem.repo; // Paket adının düzgünlüyünü yoxla

import com.ltc.companymanagmentsystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Bura boş qala bilər, JpaRepository bizə save, findAll, deleteById və s. metodlarını hazır verir.
}