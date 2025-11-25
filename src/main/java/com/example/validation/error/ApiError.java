package com.example.validation.error;

import java.util.List;
public class ApiError {
    private final String message;
    private final List<FieldErrorDetails> fieldErrors;
    private final List<GlobalErrorDetails> globalErrors;

    public ApiError(String message,
                    List<FieldErrorDetails> fieldErrors,
                    List<GlobalErrorDetails> globalErrors) {
        this.message = message;
        this.fieldErrors = fieldErrors;
        this.globalErrors = globalErrors;
    }

    public String getMessage() {
        return message;
    }

    public List<FieldErrorDetails> getFieldErrors() {
        return fieldErrors;
    }

    public List<GlobalErrorDetails> getGlobalErrors() {
        return globalErrors;
    }
}
