package com.ahgg.erp.crm.dao;

import com.ahgg.erp.crm.model.ProposalDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProposalDetailDao extends JpaRepository<ProposalDetail,Long> {
    List<ProposalDetail> findByDeletedAtIsNull();

    Optional<ProposalDetail> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT i FROM ProposalDetail i WHERE i.proposal.id = :proposal AND i.deletedAt IS NULL")
    List<ProposalDetail> findByProposalIdAndDeletedAtIsNull(@Param("proposal") Long id);
}
