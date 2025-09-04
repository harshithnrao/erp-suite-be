package com.ahgg.erp.hrms.dao;

import com.ahgg.erp.hrms.model.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeaveRequestDao extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByDeletedAtIsNull();

    Optional<LeaveRequest> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM LeaveRequest i WHERE i.employee.id = :employee AND i.deletedAt IS NULL")
    List<LeaveRequest> findByEmployeeIdAndDeletedAtIsNull(@Param("employee") Long id);

    @Query("SELECT i FROM LeaveRequest i WHERE i.leaveType.id = :leaveType AND i.deletedAt IS NULL")
    List<LeaveRequest> findByLeaveRequestIdAndDeletedAtIsNull( @Param("leaveType") Long id);
}
