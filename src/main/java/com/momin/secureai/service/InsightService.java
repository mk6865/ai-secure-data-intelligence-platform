package com.momin.secureai.service;

import com.momin.secureai.dto.request.AnalyzeOptionsDto;
import com.momin.secureai.dto.response.FindingDto;
import com.momin.secureai.enums.RiskLevel;

import java.util.List;

public interface InsightService {
    List<String> decideAction(RiskLevel riskLevel, AnalyzeOptionsDto options,List<FindingDto> findings);
}
