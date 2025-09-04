package com.ahgg.erp.hrms.dao;

import com.ahgg.erp.hrms.model.LeaveType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeaveTypeDao extends JpaRepository<LeaveType, Long> {

    List<LeaveType> findByDeletedAtIsNull();

    Optional<LeaveType> findByIdAndDeletedAtIsNull(Long id);
}
