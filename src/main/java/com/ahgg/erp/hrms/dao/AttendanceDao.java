package com.ahgg.erp.hrms.dao;

import com.ahgg.erp.hrms.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceDao extends JpaRepository<Attendance, Long> {

    List<Attendance> findByDeletedAtIsNull();

    Optional<Attendance> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Attendance i WHERE i.employee.id = :employee AND i.deletedAt IS NULL")
    List<Attendance> findByEmployeeIdAndDeletedAtIsNull(@Param("employee") Long employeeId);

    @Query("SELECT COUNT(a) FROM Attendance a WHERE a.attendanceDate = CURRENT_DATE AND a.deletedAt IS NULL")
    Long countTodayAttendance();

}
