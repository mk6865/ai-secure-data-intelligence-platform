package com.momin.secureai.service;

import com.momin.secureai.dto.request.AnalyzeOptionsDto;
import com.momin.secureai.dto.response.AnalyzeResponse;
import com.momin.secureai.enums.InputType;
import org.springframework.web.multipart.MultipartFile;

public interface AnalysisService {
    AnalyzeResponse analyzeText(String content, InputType inputType, AnalyzeOptionsDto options);
    AnalyzeResponse analyzeFile(MultipartFile file, AnalyzeOptionsDto options);
}
