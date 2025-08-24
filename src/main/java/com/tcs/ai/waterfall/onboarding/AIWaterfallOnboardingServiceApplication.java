package com.tcs.ai.waterfall.onboarding;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
@EnableScheduling
@EnableTransactionManagement
public class AIWaterfallOnboardingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AIWaterfallOnboardingServiceApplication.class, args);
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("TCS AI-Powered Waterfall Onboarding Service Started Successfully!");
        System.out.println("Author: Sumit Pawar (ID: 2221090)");
        System.out.println("=".repeat(80));
        System.out.println("All 39 AI-Enhanced Waterfall Endpoints Ready!");
        System.out.println("=".repeat(80));
    }
}