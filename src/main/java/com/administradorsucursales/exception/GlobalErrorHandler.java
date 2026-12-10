package com.administradorsucursales.exception;

import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.reactive.error.DefaultErrorAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;

import java.util.Map;

@Component
public class GlobalErrorHandler extends DefaultErrorAttributes {

    @Override
    public Map<String, Object> getErrorAttributes(ServerRequest request, ErrorAttributeOptions options) {
        Throwable error = getError(request);
        HttpStatus status = resolveStatus(error);
        return Map.of(
                "status", status.value(),
                "error", status.getReasonPhrase(),
                "message", error.getMessage()
        );
    }

    private HttpStatus resolveStatus(Throwable error) {
        String message = error.getMessage();
        if (message == null) return HttpStatus.INTERNAL_SERVER_ERROR;
        return switch (message) {
            case "Franquicia no encontrada", "Sucursal no encontrada", "Producto no encontrado" -> HttpStatus.NOT_FOUND;
            default -> HttpStatus.INTERNAL_SERVER_ERROR;
        };
    }
}