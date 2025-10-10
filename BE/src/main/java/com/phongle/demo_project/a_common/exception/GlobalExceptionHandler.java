package com.phongle.demo_project.a_common.exception;

import com.phongle.demo_project.a_common.enums.ErrorCode;
import com.phongle.demo_project.a_common.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = RuntimeException.class)
    ResponseEntity<ApiResponse<String>> handlingRuntimeException(RuntimeException exception) {
        ApiResponse<String> response = new ApiResponse<>(
                400,
                false,
                exception.getMessage(),
                "RUNTIME_ERROR",
                null,
                null
        );
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(value = AppException.class)
    ResponseEntity<ApiResponse<String>> handlingAppException(AppException exception) {
        ErrorCode errorCode = exception.getErrorCode();

        ApiResponse<String> response = new ApiResponse<>(
                400,
                false,
                errorCode.getMessage(),
                errorCode.name(),
                null,
                null
        );
        response.setCode(errorCode.getStatus().toString());

        return ResponseEntity.badRequest().body(response);
    }
}