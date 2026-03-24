package com.momin.secureai.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FindingDto {
    private String type;
    private String value;
    private String risk;
    private Integer lineNumber;
    private String description;
}
