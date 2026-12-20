package com.ecommerce.ProductsService.controlleradvice;

import com.ecommerce.ProductsService.dtos.ErrorDto;
import com.ecommerce.ProductsService.exceptions.ProductExistsException;
import com.ecommerce.ProductsService.exceptions.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ExceptionHandlerControllerAdvice {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorDto> handleProductNotFoundException(ProductNotFoundException e) {
        ErrorDto errorDto = new ErrorDto(HttpStatus.NOT_FOUND.value(),HttpStatus.NOT_FOUND.getReasonPhrase(),e.getMessage(),LocalDateTime.now(),e.getProductId());
        return new ResponseEntity<>(errorDto,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ProductExistsException.class)
    public ResponseEntity<ErrorDto> handleProductExistsException(ProductExistsException e) {
        ErrorDto errorDto = new ErrorDto(HttpStatus.CONFLICT.value(),HttpStatus.CONFLICT.getReasonPhrase(),e.getMessage(),LocalDateTime.now(),e.getProductId());
        return new ResponseEntity<>(errorDto,HttpStatus.CONFLICT);
    }
}
