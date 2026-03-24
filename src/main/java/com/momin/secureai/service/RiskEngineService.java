package com.momin.secureai.service;

import com.momin.secureai.dto.response.FindingDto;
import com.momin.secureai.enums.RiskLevel;

import java.util.List;

public interface RiskEngineService {
    int calculateRiskScore(List<FindingDto> findings);
    RiskLevel calculateRiskLevel(int score);
}
