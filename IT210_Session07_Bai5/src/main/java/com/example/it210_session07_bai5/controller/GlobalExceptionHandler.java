package com.example.it210_session07_bai5.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalStateException.class)
    public String handleFileSize(IllegalStateException ex) {
        if (ex.getMessage() != null && ex.getMessage().contains("exceeds")) {
            System.out.println("File quá lớn");
            return "error-file-size";
        }

        return "error";
    }
}