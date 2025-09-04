package com.ahgg.erp.crm.dao;

import com.ahgg.erp.crm.model.LeadFollowUp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeadFollowUpDao extends JpaRepository<LeadFollowUp,Long> {

    List<LeadFollowUp> findByDeletedAtIsNull();

    Optional<LeadFollowUp> findByIdAndDeletedAtIsNull(Long id);
    @Query("SELECT COUNT(lf) FROM LeadFollowUp lf WHERE lf.visitDate = CURRENT_DATE AND lf.deletedAt IS NULL")
    Long countTodayLeadFollowUps();


    @Query("SELECT i FROM LeadFollowUp i WHERE i.lead.id =:lead AND i.deletedAt IS NULL ")
    List<LeadFollowUp> findByLeadIdAndDeletedAtIsNull(@Param("lead") Long id);
}
