package com.ecommerce.inventory_service.exception;

import com.ecommerce.inventory_service.dtos.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import reactor.core.publisher.Mono;

@ControllerAdvice
public class RestExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public Mono<ResponseEntity<APIResponse>> resourceNotFoundException(ResourceNotFoundException ex) {
        APIResponse apiResponse = APIResponse.builder()
                .valid(false)
                .object(null)
                .error(ex.getMessage())
                .build();
        return Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse));
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public Mono<ResponseEntity<APIResponse>> ResourceAlreadyExistsException(ResourceAlreadyExistsException ex) {
        APIResponse apiResponse = APIResponse.builder()
                .valid(false)
                .object(null)
                .error(ex.getMessage())
                .build();
        return Mono.just(ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiResponse));
    }
}
