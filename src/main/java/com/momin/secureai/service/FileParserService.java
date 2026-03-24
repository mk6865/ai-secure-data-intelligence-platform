package com.momin.secureai.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileParserService {
    String parse(MultipartFile file);

}
