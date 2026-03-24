package com.momin.secureai.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalyzeResponse {
    private String summary;
    private String contentType;
    private List<FindingDto> findings;
    private Integer riskScore;
    private String riskLevel;
    private String action;
    private List<String> insights;
    private String maskedContent;
}
