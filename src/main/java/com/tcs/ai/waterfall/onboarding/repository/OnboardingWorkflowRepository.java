package com.tcs.ai.waterfall.onboarding.repository;

import com.tcs.ai.waterfall.onboarding.entity.OnboardingWorkflow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OnboardingWorkflowRepository extends JpaRepository<OnboardingWorkflow, Long> {
}