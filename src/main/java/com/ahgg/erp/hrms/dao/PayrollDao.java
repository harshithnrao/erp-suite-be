package com.ahgg.erp.hrms.dao;

import com.ahgg.erp.hrms.model.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PayrollDao extends JpaRepository<Payroll, Long> {

    List<Payroll> findByDeletedAtIsNull();

    Optional<Payroll> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Payroll i WHERE i.employee.id = :employee AND i.deletedAt IS NULL")
    List<Payroll> findByEmployeeIdAndDeletedAtIsNull(@Param("employee") Long employeeId);
}
