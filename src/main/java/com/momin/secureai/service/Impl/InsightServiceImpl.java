package com.momin.secureai.service.Impl;

import com.momin.secureai.dto.request.AnalyzeOptionsDto;
import com.momin.secureai.dto.response.FindingDto;
import com.momin.secureai.enums.RiskLevel;
import com.momin.secureai.service.InsightService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class InsightServiceImpl implements InsightService {
    @Override
    public List<String> decideAction(RiskLevel riskLevel, AnalyzeOptionsDto options,List<FindingDto> findings) {
        List<String> insights = new ArrayList<>();

        Set<String> findingTypes = findings.stream()
                .map(FindingDto::getType)
                .collect(Collectors.toSet());

        if (findingTypes.contains("PASSWORD")) {
            insights.add("Sensitive credentials exposed in plain text.");
        }
        if (findingTypes.contains("API_KEY")) {
            insights.add("API key exposed and may allow unauthorized access.");
        }
        if (findingTypes.contains("TOKEN")) {
            insights.add("Authentication token exposure detected.");
        }
        if (findingTypes.contains("STACK_TRACE")) {
            insights.add("Stack trace reveals internal implementation details.");
        }
        if (findingTypes.contains("FAILED_LOGIN")) {
            insights.add("Repeated authentication failure patterns may indicate brute-force attempts.");
        }
        if (findingTypes.contains("DEBUG_LEAK")) {
            insights.add("Debug information may expose internal system behavior.");
        }
        if (findingTypes.contains("EMAIL")) {
            insights.add("Personally identifiable information detected in the content.");
        }

        if (insights.isEmpty()) {
            insights.add("No major security issues detected.");
        }

        insights.add("Overall assessed risk level: " + riskLevel.name());

        return insights;
    }


}
