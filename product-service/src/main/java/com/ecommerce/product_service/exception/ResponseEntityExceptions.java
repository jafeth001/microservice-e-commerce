package com.ecommerce.product_service.exception;

import com.ecommerce.product_service.dtos.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import reactor.core.publisher.Mono;

@ControllerAdvice
public class ResponseEntityExceptions {
    @ExceptionHandler(ProductAlreadyExistsException.class)
    public Mono<ResponseEntity<APIResponse>> productAlreadyExistsException(ProductAlreadyExistsException ex) {
        APIResponse apiResponse = APIResponse.builder()
                .valid(false)
                .object(null)
                .error(ex.getMessage())
                .build();
        return Mono.just(ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiResponse));
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public Mono<ResponseEntity<APIResponse>> productNotFoundException(ProductNotFoundException ex){
        APIResponse apiResponse = APIResponse.builder()
                .valid(false)
                .object(null)
                .error(ex.getMessage())
                .build();
        return Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse));
    }

}
