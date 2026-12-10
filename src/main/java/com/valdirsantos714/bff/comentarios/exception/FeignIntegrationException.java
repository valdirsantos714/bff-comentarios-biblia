package com.valdirsantos714.bff.comentarios.exception;

import org.springframework.http.HttpStatus;

public class FeignIntegrationException extends ApiException {

    public FeignIntegrationException(String message, Throwable cause) {
        super(ErrorCode.BFF_COMENTARIOS_006, HttpStatus.INTERNAL_SERVER_ERROR, message, cause);
    }

    public FeignIntegrationException(HttpStatus status, String message, Throwable cause) {
        super(ErrorCode.BFF_COMENTARIOS_006, status, message, cause);
    }
}
