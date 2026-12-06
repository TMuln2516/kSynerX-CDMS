package com.example.inventory.exception;

import com.example.inventory.dto.respone.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(value = RuntimeException.class)
    ResponseEntity<ApiResponse> handlingRuntimeException(RuntimeException exception) {
        return ResponseEntity.badRequest().body(ApiResponse.builder()
                .code(400)
                .message(exception.getMessage())
                .build());
    }

    @ExceptionHandler(value = MyException.class)
    ResponseEntity<ApiResponse> handlingMyException(MyException exception) {
        return ResponseEntity.status(exception.getErrorCode().getCode()).body(
                ApiResponse.builder()
                        .code(exception.getErrorCode().getCode())
                        .message(exception.getErrorCode().getMessage())
                        .build());
    }
}
