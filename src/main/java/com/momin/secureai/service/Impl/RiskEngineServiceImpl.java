package com.momin.secureai.service.Impl;

import com.momin.secureai.dto.response.FindingDto;
import com.momin.secureai.enums.FindingType;
import com.momin.secureai.enums.RiskLevel;
import com.momin.secureai.service.RiskEngineService;
import com.momin.secureai.util.RiskScoreUtil;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class RiskEngineServiceImpl implements RiskEngineService {
    @Override
    public int calculateRiskScore(List<FindingDto> findings) {
        return findings.stream()
                .mapToInt(finding -> RiskScoreUtil.getScore(FindingType.valueOf(finding.getType())))
                .sum();
    }

    @Override
    public RiskLevel calculateRiskLevel(int score) {
        if (score <= 2) return RiskLevel.LOW;
        if (score <= 5) return RiskLevel.MEDIUM;
        if (score <= 9) return RiskLevel.HIGH;
        return RiskLevel.CRITICAL;
    }
}
