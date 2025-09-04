package com.ahgg.erp.hrms.dao;

import com.ahgg.erp.hrms.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DocumentDao extends JpaRepository<Document, Long> {

    List<Document> findByDeletedAtIsNull();

    Optional<Document> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM Document i WHERE i.employee.id = :employee AND i.deletedAt IS NULL")
    List<Document> findByEmployeeIdAndDeletedAtIsNull(@Param("employee")Long employeeId);

    boolean existsByDocumentNumber(String documentNumber);
}
