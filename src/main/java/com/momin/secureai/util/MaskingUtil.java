package com.momin.secureai.util;

import java.util.List;

public final class MaskingUtil {

    private MaskingUtil() {
    }

    public static String maskValue(String value) {
        if (value == null || value.isBlank()) {
            return value;
        }
        if (value.length() <= 4) {
            return "*".repeat(value.length());
        }
        return value.substring(0, 2) + "*".repeat(value.length() - 4) + value.substring(value.length() - 2);
    }

    public static String maskContent(String content, List<String> sensitiveValues) {
        String masked = content;
        if (masked == null || sensitiveValues == null) {
            return masked;
        }

        for (String value : sensitiveValues) {
            if (value != null && !value.isBlank()) {
                masked = masked.replace(value, maskValue(value));
            }
        }
        return masked;
    }
}
