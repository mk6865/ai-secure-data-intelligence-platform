package com.momin.secureai.service;

import com.momin.secureai.dto.response.FindingDto;

import java.util.List;

public interface LogAnalyzerService {
    List<FindingDto> detect(String content);
}
