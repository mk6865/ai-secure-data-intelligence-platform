package com.momin.secureai.service.Impl;

import com.momin.secureai.service.FileParserService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.momin.secureai.exception.AnalysisException;

import com.momin.secureai.util.FileValidationUtil;


import java.nio.charset.StandardCharsets;



@Service
public class FileParserServiceImpl implements FileParserService {
    @Override
    public String parse(MultipartFile file) {
        try {
                FileValidationUtil.validate(file);
                return new String(file.getBytes(), StandardCharsets.UTF_8);
        } catch (Exception ex) {
                throw new AnalysisException("Failed to parse file", ex);
            }
        }
}

