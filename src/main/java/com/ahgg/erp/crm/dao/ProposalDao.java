package com.ahgg.erp.crm.dao;

import com.ahgg.erp.crm.model.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProposalDao extends JpaRepository<Proposal,Long> {

    List<Proposal> findByDeletedAtIsNull();

    Optional<Proposal> findByIdAndDeletedAtIsNull(Long id);
    @Query("SELECT COUNT(p) FROM Proposal p WHERE p.deletedAt IS NULL")
    Long countAllProposals();


    @Query("SELECT i FROM Proposal i WHERE i.customer.id= :customer AND i.deletedAt IS NULL")
    List<Proposal> findByCustomerIdAndDeletedAtIsNull(@Param("customer") Long id);
}
