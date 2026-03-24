package com.momin.secureai.controller;

import com.momin.secureai.dto.request.AnalyzeOptionsDto;
import com.momin.secureai.dto.request.AnalyzeTextRequest;
import com.momin.secureai.dto.response.AnalyzeResponse;
import com.momin.secureai.service.AnalysisService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
@RestController
@RequestMapping("/api/analyze")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AnalysisController {
    private final AnalysisService analysisService;

    @PostMapping("/text")
    public AnalyzeResponse analyzeText(@Valid @RequestBody AnalyzeTextRequest request) {
        return analysisService.analyzeText(
                request.getContent(),
                request.getInputType(),
                request.getOptions()
        );
    }

    @PostMapping(value = "/file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public AnalyzeResponse analyzeFile(
            @RequestPart("file") MultipartFile file,
            @RequestParam(defaultValue = "true") boolean mask,
            @RequestParam(defaultValue = "true") boolean blockHighRisk,
            @RequestParam(defaultValue = "true") boolean logAnalysis
    ) {
        AnalyzeOptionsDto options = AnalyzeOptionsDto.builder()
                .mask(mask)
                .blockHighRisk(blockHighRisk)
                .logAnalysis(logAnalysis)
                .build();

        return analysisService.analyzeFile(file, options);
    }
}
