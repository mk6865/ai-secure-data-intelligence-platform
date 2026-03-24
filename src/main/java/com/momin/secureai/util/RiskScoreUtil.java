package com.momin.secureai.util;

import com.momin.secureai.enums.FindingType;

public final class RiskScoreUtil {
    private RiskScoreUtil() {
    }

    public static int getScore(FindingType type) {
        return switch (type) {
            case EMAIL -> 1;
            case PHONE -> 1;
            case STACK_TRACE -> 3;
            case FAILED_LOGIN -> 4;
            case SUSPICIOUS_IP -> 3;
            case DEBUG_LEAK -> 3;
            case API_KEY -> 5;
            case TOKEN -> 5;
            case PASSWORD -> 6;
        };
    }

    public static String getRiskLabel(FindingType type) {
        return switch (type) {
            case EMAIL, PHONE -> "LOW";
            case STACK_TRACE, FAILED_LOGIN, SUSPICIOUS_IP, DEBUG_LEAK -> "MEDIUM";
            case API_KEY, TOKEN -> "HIGH";
            case PASSWORD -> "CRITICAL";
        };
    }
}
