package com.momin.secureai.service.Impl;

import com.momin.secureai.dto.response.FindingDto;
import com.momin.secureai.enums.FindingType;
import com.momin.secureai.service.DetectionService;
import com.momin.secureai.util.RegexPatterns;
import com.momin.secureai.util.RiskScoreUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


@Service
public class DetectionServiceImpl implements DetectionService {
    @Override
    public List<FindingDto> detect(String content) {
        List<FindingDto> findings = new ArrayList<>();

        findings.addAll(findMatches(content, RegexPatterns.EMAIL, FindingType.EMAIL, "Email detected", false));
        findings.addAll(findMatches(content, RegexPatterns.PHONE, FindingType.PHONE, "Phone number detected", false));
        findings.addAll(findMatches(content, RegexPatterns.PASSWORD, FindingType.PASSWORD, "Password exposed in plain text", true));
        findings.addAll(findMatches(content, RegexPatterns.API_KEY, FindingType.API_KEY, "API key exposed", true));
        findings.addAll(findMatches(content, RegexPatterns.TOKEN, FindingType.TOKEN, "Token exposed", true));
        findings.addAll(findMatches(content, RegexPatterns.STACK_TRACE, FindingType.STACK_TRACE, "Stack trace or exception details detected", false));
        findings.addAll(findMatches(content, RegexPatterns.FAILED_LOGIN, FindingType.FAILED_LOGIN, "Failed login pattern detected", false));
        findings.addAll(findMatches(content, RegexPatterns.DEBUG_LEAK, FindingType.DEBUG_LEAK, "Debug leak detected", false));
        findings.addAll(findMatches(content, RegexPatterns.SUSPICIOUS_IP, FindingType.SUSPICIOUS_IP, "IP address detected", false));

        return findings;
    }

    private List<FindingDto> findMatches(String content,
                                         String regex,
                                         FindingType type,
                                         String description,
                                         boolean useCapturedSecret) {

        List<FindingDto> findings = new ArrayList<>();
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(content);

        while (matcher.find()) {
            String value;
            if (useCapturedSecret && matcher.groupCount() >= 2) {
                value = matcher.group(2);
            } else {
                value = matcher.group();
            }

            findings.add(FindingDto.builder()
                    .type(type.name())
                    .value(value)
                    .risk(RiskScoreUtil.getRiskLabel(type))
                    .lineNumber(null)
                    .description(description)
                    .build());
        }

        return findings;
    }
}
