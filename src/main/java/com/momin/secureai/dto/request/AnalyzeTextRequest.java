package com.momin.secureai.dto.request;

import com.momin.secureai.enums.InputType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalyzeTextRequest {
    @NotNull(message = "inputType is required")
    private InputType inputType;

    @NotBlank(message = "content is required")
    private String content;

    @Valid
    @Builder.Default
    private AnalyzeOptionsDto options = AnalyzeOptionsDto.builder().build();
}
