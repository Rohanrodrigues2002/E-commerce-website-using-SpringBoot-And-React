package com.ecommerce.Backend.exeption;

import com.ecommerce.Backend.config.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyGlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> handleResourceNotFound(ResourceNotFoundException e) {
        ApiResponse apiResponse = new ApiResponse(e.getMessage(), 404);
        return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(APIException.class)
    public ResponseEntity<ApiResponse> handleAPIException(APIException e) {
        ApiResponse apiResponse = new ApiResponse(e.getMessage(), 404);
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);

    }
}
