package com.momin.secureai.service.Impl;

import com.momin.secureai.dto.request.AnalyzeOptionsDto;
import com.momin.secureai.dto.response.AnalyzeResponse;
import com.momin.secureai.enums.InputType;
import com.momin.secureai.service.AnalysisService;
import org.springframework.web.multipart.MultipartFile;

import com.momin.secureai.dto.response.FindingDto;
import com.momin.secureai.enums.ActionType;
import com.momin.secureai.enums.InputType;
import com.momin.secureai.enums.RiskLevel;
import com.momin.secureai.service.*;
import com.momin.secureai.util.MaskingUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class AnalysisServiceImpl implements AnalysisService {
    private final DetectionService detectionService;
    private final LogAnalyzerService logAnalyzerService;
    private final RiskEngineService riskEngineService;
    private final PolicyEngineService policyEngineService;
    private final InsightService insightService;
    private final FileParserService fileParserService;
    @Override
    public AnalyzeResponse analyzeText(String content, InputType inputType, AnalyzeOptionsDto options) {
        List<FindingDto> findings = analyzeContent(content, inputType, options);
        return buildResponse(content, inputType.name(), findings, options);
    }

    @Override
    public AnalyzeResponse analyzeFile(MultipartFile file, AnalyzeOptionsDto options) {
        String content = fileParserService.parse(file);
        String fileName = file.getOriginalFilename() == null ? "" : file.getOriginalFilename().toLowerCase();
        InputType inputType = fileName.endsWith(".log") ? InputType.LOG : InputType.FILE;

        List<FindingDto> findings = analyzeContent(content, inputType, options);
        return buildResponse(content, inputType.name(), findings, options);
    }
    private List<FindingDto> analyzeContent(String content, InputType inputType, AnalyzeOptionsDto options) {
        List<FindingDto> findings = new ArrayList<>();

        if (inputType == InputType.LOG || options.isLogAnalysis()) {
            findings.addAll(logAnalyzerService.detect(content));
        } else {
            findings.addAll(detectionService.detect(content));
        }

        return findings;
    }

    private AnalyzeResponse buildResponse(String originalContent,
                                          String contentType,
                                          List<FindingDto> findings,
                                          AnalyzeOptionsDto options) {

        int riskScore = riskEngineService.calculateRiskScore(findings);
        RiskLevel riskLevel = riskEngineService.calculateRiskLevel(riskScore);
        ActionType action = policyEngineService.decideAction(riskLevel, options);

        List<String> sensitiveValues = findings.stream()
                .map(FindingDto::getValue)
                .filter(value -> value != null && !value.isBlank())
                .distinct()
                .toList();

        String maskedContent = options.isMask()
                ? MaskingUtil.maskContent(originalContent, sensitiveValues)
                : originalContent;

        String summary = findings.isEmpty()
                ? "No sensitive content or major security issues found."
                : "Content contains sensitive data and/or security-related findings.";

        return AnalyzeResponse.builder()
                .summary(summary)
                .contentType(contentType)
                .findings(findings)
                .riskScore(riskScore)
                .riskLevel(riskLevel.name())
                .action(action.name())
                .insights(insightService.decideAction(riskLevel,options,findings))
                .maskedContent(maskedContent)
                .build();
}
}
