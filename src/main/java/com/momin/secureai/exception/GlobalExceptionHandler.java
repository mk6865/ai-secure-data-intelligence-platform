package com.momin.secureai.exception;

import com.momin.secureai.dto.response.RiskSummaryDto;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(InvalidFileException.class)
    public ResponseEntity<RiskSummaryDto> handleInvalidFile(InvalidFileException ex) {
        return ResponseEntity.badRequest().body(
                RiskSummaryDto.builder()
                        .timestamp(LocalDateTime.now())
                        .status(HttpStatus.BAD_REQUEST.value())
                        .error("Invalid File")
                        .details(List.of(ex.getMessage()))
                        .build()
        );
    }

    @ExceptionHandler(AnalysisException.class)
    public ResponseEntity<RiskSummaryDto> handleAnalysis(AnalysisException ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                RiskSummaryDto.builder()
                        .timestamp(LocalDateTime.now())
                        .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                        .error("Analysis Error")
                        .details(List.of(ex.getMessage()))
                        .build()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RiskSummaryDto> handleValidation(MethodArgumentNotValidException ex) {
        List<String> details = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .toList();

        return ResponseEntity.badRequest().body(
                RiskSummaryDto.builder()
                        .timestamp(LocalDateTime.now())
                        .status(HttpStatus.BAD_REQUEST.value())
                        .error("Validation Error")
                        .details(details)
                        .build()
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<RiskSummaryDto> handleGeneric(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                RiskSummaryDto.builder()
                        .timestamp(LocalDateTime.now())
                        .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                        .error("Unexpected Error")
                        .details(List.of(ex.getMessage()))
                        .build()
        );
    }
}
