package com.momin.secureai.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalyzeOptionsDto {
    @Builder.Default
    private boolean mask = true;

    @Builder.Default
    private boolean blockHighRisk = true;

    @Builder.Default
    private boolean logAnalysis = true;

}
