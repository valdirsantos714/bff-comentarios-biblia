package com.valdirsantos714.bff.comentarios.exception;

import feign.FeignException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiError> handleApiException(ApiException exception, HttpServletRequest request) {
        ApiError error = build(exception.getStatus(), exception.getErrorCode(), request);
        return ResponseEntity.status(exception.getStatus()).body(error);
    }

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<ApiError> handleFeignException(FeignException exception, HttpServletRequest request) {
        ErrorCode code = ErrorCode.BFF_COMENTARIOS_004;
        HttpStatus status = exception.status() == 404
                ? HttpStatus.NOT_FOUND
                : exception.status() >= 400 && exception.status() < 500
                        ? HttpStatus.BAD_GATEWAY
                        : HttpStatus.SERVICE_UNAVAILABLE;
        ApiError error = build(status, code, request);
        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiError> handleMissingParameter(
            MissingServletRequestParameterException exception,
            HttpServletRequest request
    ) {
        ApiError error = build(HttpStatus.BAD_REQUEST, ErrorCode.BFF_COMENTARIOS_001, request);
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(
            MethodArgumentNotValidException exception,
            HttpServletRequest request
    ) {
        ApiError error = build(HttpStatus.BAD_REQUEST, ErrorCode.BFF_COMENTARIOS_003, request);
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiError> handleTypeMismatch(
            MethodArgumentTypeMismatchException exception,
            HttpServletRequest request
    ) {
        ApiError error = build(HttpStatus.BAD_REQUEST, ErrorCode.BFF_COMENTARIOS_003, request);
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleUnhandledException(
            Exception exception,
            HttpServletRequest request
    ) {
        ApiError error = build(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ErrorCode.BFF_COMENTARIOS_005,
                request
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    private ApiError build(HttpStatus status, ErrorCode code, HttpServletRequest request) {
        return new ApiError(
                Instant.now(),
                status.value(),
                code.name(),
                code.getMessage(),
                request.getRequestURI()
        );
    }
}
