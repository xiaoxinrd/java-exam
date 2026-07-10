package com.example.exam.core.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.exam.core.result.Result;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AuthException.class)
    public Result<?> authException(AuthException e) {
        return Result.fail(e.getCode(), e.getMessage());
    }
}
