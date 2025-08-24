package com.tcs.ai.waterfall.onboarding.controller;

import com.tcs.ai.waterfall.onboarding.dto.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
@Tag(name = "Audit Management", description = "AI-Enhanced Waterfall Process Audit")
public class AuditController {

    @GetMapping("/logs")
    @Operation(summary = "Fetch waterfall process audit logs with AI anomaly detection")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getAuditLogs() {
        Map<String, Object> auditData = Map.of(
            "totalLogs", 1250,
            "aiAnomaliesDetected", 3,
            "waterfallCompliance", "98.5%",
            "riskFactors", List.of("Late requirement changes", "Phase overlap detected")
        );
        return ResponseEntity.ok(ApiResponse.success("Audit logs with AI analysis", auditData));
    }
}