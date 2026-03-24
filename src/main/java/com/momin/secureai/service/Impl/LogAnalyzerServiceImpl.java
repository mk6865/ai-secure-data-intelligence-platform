package com.momin.secureai.service.Impl;

import com.momin.secureai.dto.response.FindingDto;
import com.momin.secureai.service.LogAnalyzerService;
import com.momin.secureai.enums.FindingType;
import com.momin.secureai.service.LogAnalyzerService;
import com.momin.secureai.util.RegexPatterns;
import com.momin.secureai.util.RiskScoreUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import java.util.List;
@Service
public class LogAnalyzerServiceImpl implements LogAnalyzerService {
    @Override
    public List<FindingDto> detect(String content) {
        List<FindingDto> findings = new ArrayList<>();
        String[] lines = content.split("\\R");

        for (int i = 0; i < lines.length; i++) {
            int lineNumber = i + 1;
            String line = lines[i];

            findings.addAll(findMatchesInLine(line, lineNumber, RegexPatterns.EMAIL, FindingType.EMAIL, "Email found in log", false));
            findings.addAll(findMatchesInLine(line, lineNumber, RegexPatterns.PHONE, FindingType.PHONE, "Phone number found in log", false));
            findings.addAll(findMatchesInLine(line, lineNumber, RegexPatterns.PASSWORD, FindingType.PASSWORD, "Password exposed in log", true));
            findings.addAll(findMatchesInLine(line, lineNumber, RegexPatterns.API_KEY, FindingType.API_KEY, "API key exposed in log", true));
            findings.addAll(findMatchesInLine(line, lineNumber, RegexPatterns.TOKEN, FindingType.TOKEN, "Token exposed in log", true));
            findings.addAll(findMatchesInLine(line, lineNumber, RegexPatterns.STACK_TRACE, FindingType.STACK_TRACE, "Stack trace detected in log", false));
            findings.addAll(findMatchesInLine(line, lineNumber, RegexPatterns.FAILED_LOGIN, FindingType.FAILED_LOGIN, "Failed login in log", false));
            findings.addAll(findMatchesInLine(line, lineNumber, RegexPatterns.DEBUG_LEAK, FindingType.DEBUG_LEAK, "Debug leak in log", false));
            findings.addAll(findMatchesInLine(line, lineNumber, RegexPatterns.SUSPICIOUS_IP, FindingType.SUSPICIOUS_IP, "IP address found in log", false));
        }

        return findings;
    }

    private List<FindingDto> findMatchesInLine(String line,
                                               int lineNumber,
                                               String regex,
                                               FindingType type,
                                               String description,
                                               boolean useCapturedSecret) {

        List<FindingDto> findings = new ArrayList<>();
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(line);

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
                    .lineNumber(lineNumber)
                    .description(description)
                    .build());
        }

        return findings;
    }
}
