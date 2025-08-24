package com.tcs.ai.waterfall.onboarding.repository;

import com.tcs.ai.waterfall.onboarding.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
}