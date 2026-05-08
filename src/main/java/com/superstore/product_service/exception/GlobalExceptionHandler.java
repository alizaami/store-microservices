package com.superstore.product_service.exception;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductException.class)
    public void handleProductExceptoin(ProductException productException){

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleBeenValidation(MethodArgumentNotValidException beans){

        Map<String, String> map = new HashMap<>();

        for (FieldError bean:beans.getBindingResult().getFieldErrors()){
            map.put(bean.getField(), bean.getDefaultMessage());
        }
        return map;
    }

}
