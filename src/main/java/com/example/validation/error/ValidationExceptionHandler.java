package com.example.validation.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ValidationExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {

        BindingResult result = ex.getBindingResult();

        List<FieldErrorDetails> fieldErrors = result.getFieldErrors().stream()
                .map(e -> new FieldErrorDetails(e.getField(), e.getDefaultMessage()))
                .collect(Collectors.toList());

        List<GlobalErrorDetails> globalErrors = result.getGlobalErrors().stream()
                .map(e -> new GlobalErrorDetails(e.getDefaultMessage()))
                .collect(Collectors.toList());

        ApiError apiError = new ApiError(
                "Validation failed",
                fieldErrors,
                globalErrors
        );

        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }
}
