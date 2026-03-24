package com.momin.secureai.util;

import com.momin.secureai.exception.InvalidFileException;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public final class FileValidationUtil {
    private FileValidationUtil() {
    }

    private static final List<String> ALLOWED_EXTENSIONS = List.of("txt", "log");

    public static void validate(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new InvalidFileException("File is empty or missing");
        }

        String fileName = file.getOriginalFilename();
        if (fileName == null || !fileName.contains(".")) {
            throw new InvalidFileException("Invalid file name");
        }

        String extension = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new InvalidFileException("Only .txt and .log files are supported in MVP");
        }
    }
}
