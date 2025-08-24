package com.tcs.ai.waterfall.onboarding.repository;

import com.tcs.ai.waterfall.onboarding.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}