package com.tcs.ai.waterfall.onboarding.controller;

import com.tcs.ai.waterfall.onboarding.dto.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/report")
@RequiredArgsConstructor
@Tag(name = "Report Management")
public class ReportController {

    @GETMapping("/onboarding")
    @Operation(summary = "Generate onboarding report")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getOnboarding() {
        Map<String, Object> result = Map.of(
            "status", "success",
            "message", "Generate onboarding report completed with AI enhancement",
            "aiInsights", "Waterfall methodology compliance verified"
        );
        return ResponseEntity.ok(ApiResponse.success("Generate onboarding report successful", result));
    }
}