package com.ahgg.erp.hrms.dao;

import com.ahgg.erp.hrms.model.Department;
import com.ahgg.erp.hrms.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeDao extends JpaRepository<Employee, Long> {

    List<Employee> findByDeletedAtIsNull();

    Optional<Employee> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Employee i WHERE i.department.id = :department AND i.deletedAt IS NULL")
    List<Employee> findByDepartmentIdAndDeletedAtIsNull(@Param("department") Long id);

    Long countByDeletedAtIsNull();

    @Query("SELECT COUNT(e) FROM Employee e WHERE e.deletedAt IS NULL")
    Long countAllEmployees();

    Optional<Employee> findByEmailAndPassword(String email, String password);

    boolean existsByEmail(String email);

    Optional<Employee> findByEmail(String email);
}
