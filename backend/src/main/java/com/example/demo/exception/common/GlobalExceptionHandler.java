package com.example.demo.exception.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.example.demo.exception.auth.CredencialesInvalidasException;
import com.example.demo.dto.common.ResponseApi;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CredencialesInvalidasException.class)
    ResponseEntity<ResponseApi<Void>> handleInvalidCredentials(CredencialesInvalidasException exception) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ResponseApi.error("UNAUTHORIZED", exception.getMessage(), null));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    ResponseEntity<ResponseApi<Void>> handleBadRequest(IllegalArgumentException exception) {
        return ResponseEntity.badRequest()
                .body(ResponseApi.error("BAD_REQUEST", exception.getMessage(), null));
    }

    @ExceptionHandler(RecursoNoEncontradoException.class)
    ResponseEntity<ResponseApi<Void>> handleNotFound(RecursoNoEncontradoException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ResponseApi.error("NOT_FOUND", exception.getMessage(), null));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ResponseApi<Void>> handleValidation(MethodArgumentNotValidException exception) {
        var detail = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));
        return ResponseEntity.badRequest().body(ResponseApi.error("BAD_REQUEST", detail, null));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    ResponseEntity<ResponseApi<Void>> handleConstraintViolation(ConstraintViolationException exception) {
        var detail = exception.getConstraintViolations().stream()
                .map(violation -> violation.getPropertyPath() + ": " + violation.getMessage())
                .collect(Collectors.joining("; "));
        return ResponseEntity.badRequest().body(ResponseApi.error("BAD_REQUEST", detail, null));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    ResponseEntity<ResponseApi<Void>> handleUnreadableRequest(HttpMessageNotReadableException exception) {
        return ResponseEntity.badRequest()
                .body(ResponseApi.error("BAD_REQUEST", "El cuerpo JSON no es válido", null));
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<ResponseApi<Void>> handleUnexpected(Exception exception) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ResponseApi.error("INTERNAL_ERROR", "Error interno del servidor", null));
    }
}
