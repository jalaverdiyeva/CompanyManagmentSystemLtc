package com.ltc.companymanagmentsystem.repo;
import com.ltc.companymanagmentsystem.entity.Department;
import com.ltc.companymanagmentsystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
//    @Query("SELECT e FROM Employee e WHERE e.salary > :salary")
//    List<Employee> findBySalary(@Param("salary") Double salary);


    // JPQL (Hibernate dilində - Bu daha çox tövsiyə olunur)
    @Query("SELECT e FROM Employee e WHERE e.salary > :salary")
    List<Employee> findBySalaryJPQL(@Param("salary") Double salary);
}