package com.ahgg.erp.hrms.dao;

import com.ahgg.erp.hrms.model.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenDao extends JpaRepository<RefreshToken,Long> {
    Optional<RefreshToken> findByToken(String token);
}
