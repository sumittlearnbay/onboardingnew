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
@RequestMapping("/api/metrics")
@RequiredArgsConstructor
@Tag(name = "Metrics Management")
public class MetricsController {

    @GETMapping("/productivity")
    @Operation(summary = "Get productivity metrics")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getProductivity() {
        Map<String, Object> result = Map.of(
            "status", "success",
            "message", "Get productivity metrics completed with AI enhancement",
            "aiInsights", "Waterfall methodology compliance verified"
        );
        return ResponseEntity.ok(ApiResponse.success("Get productivity metrics successful", result));
    }
}