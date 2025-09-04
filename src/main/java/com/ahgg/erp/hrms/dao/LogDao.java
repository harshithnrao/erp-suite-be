package com.ahgg.erp.hrms.dao;

import com.ahgg.erp.hrms.model.Log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LogDao extends JpaRepository<Log,Long> {
    List<Log> findByDeletedAtIsNull();

    Optional<Log> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Log i WHERE i.employee.id = :employee AND i.deletedAt IS NULL")
    List<Log> findByEmployeeIdAndDeletedAtIsNull(@Param("employee") Long employeeId);
}
