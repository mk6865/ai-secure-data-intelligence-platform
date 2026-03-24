package com.momin.secureai.service;

import com.momin.secureai.dto.request.AnalyzeOptionsDto;
import com.momin.secureai.enums.ActionType;
import com.momin.secureai.enums.RiskLevel;

public interface PolicyEngineService {
    ActionType decideAction(RiskLevel riskLevel, AnalyzeOptionsDto options);
}
