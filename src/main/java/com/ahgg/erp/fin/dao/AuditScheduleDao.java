package com.ahgg.erp.fin.dao;

import com.ahgg.erp.fin.model.AuditSchedule;
import com.ahgg.erp.fin.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuditScheduleDao extends JpaRepository<AuditSchedule,Long> {
    List<AuditSchedule> findByDeletedAtIsNull();

    Optional<AuditSchedule> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM AuditSchedule i WHERE i.employee.id = :employee AND i.deletedAt IS NULL")
    List<AuditSchedule> findByEmployeeIdAndDeletedAtIsNull(@Param("employee") Long id);

    Long countByDeletedAtIsNull();
    @Query("SELECT a FROM AuditSchedule a WHERE a.auditDate < CURRENT_DATE AND a.deletedAt IS NULL ORDER BY a.auditDate DESC")
    List<AuditSchedule> findPreviousAudits();


}
