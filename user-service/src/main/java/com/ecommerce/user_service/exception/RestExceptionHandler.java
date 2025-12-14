package com.ecommerce.user_service.exception;


import com.ecommerce.user_service.dtos.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import reactor.core.publisher.Mono;

@ControllerAdvice
public class RestExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public Mono<ResponseEntity<APIResponse>> resourceNotFoundException(UserNotFoundException ex) {
        APIResponse apiResponse = APIResponse.builder()
                .valid(false)
                .object(null)
                .error(ex.getMessage())
                .build();
        return Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse));
    }

}
