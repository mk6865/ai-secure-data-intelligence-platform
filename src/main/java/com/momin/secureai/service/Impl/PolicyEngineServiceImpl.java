package com.momin.secureai.service.Impl;

import com.momin.secureai.dto.request.AnalyzeOptionsDto;
import com.momin.secureai.enums.ActionType;
import com.momin.secureai.enums.RiskLevel;
import com.momin.secureai.service.PolicyEngineService;
import org.springframework.stereotype.Service;

@Service
public class PolicyEngineServiceImpl implements PolicyEngineService {
    @Override
    public ActionType decideAction(RiskLevel riskLevel, AnalyzeOptionsDto options) {
        if ((riskLevel == RiskLevel.HIGH || riskLevel == RiskLevel.CRITICAL) && options.isBlockHighRisk()) {
            return ActionType.BLOCKED;
        }

        if (options.isMask()) {
            return ActionType.MASKED;
        }

        return ActionType.ALLOWED;
    }
}
