package com.tcs.ai.waterfall.onboarding.repository;

import com.tcs.ai.waterfall.onboarding.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}