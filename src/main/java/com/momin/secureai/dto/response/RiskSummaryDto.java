package com.momin.secureai.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@Builder
public class RiskSummaryDto {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private List<String> details;
}
