package com.ahgg.erp.scm.dao;

import com.ahgg.erp.scm.model.Zone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ZoneDao extends JpaRepository<Zone, Long> {

    List<Zone> findByDeletedAtIsNull();

    Optional<Zone> findByIdAndDeletedAtIsNull(Long id);

    boolean existsByCode(String code);

    @Query("SELECT COUNT(z) FROM Zone z WHERE z.deletedAt IS NULL")
    Long countAllZones();

    Optional<Zone> findByCodeAndDeletedAtIsNull( String zoneCode);
}
