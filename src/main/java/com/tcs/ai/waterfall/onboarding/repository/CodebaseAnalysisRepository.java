package com.tcs.ai.waterfall.onboarding.repository;

import com.tcs.ai.waterfall.onboarding.entity.CodebaseAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodebaseAnalysisRepository extends JpaRepository<CodebaseAnalysis, Long> {
}