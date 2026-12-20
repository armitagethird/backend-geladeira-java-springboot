package com.example.armitagethird.geladeira.controller;

import com.example.armitagethird.geladeira.service.FoodNameConflictException;
import com.example.armitagethird.geladeira.service.FoodNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Traduz exceções em respostas HTTP no formato ProblemDetail (RFC 9457).
 * Herdar de ResponseEntityExceptionHandler faz os erros do próprio Spring (validação, JSON
 * malformado) saírem no mesmo formato.
 */
@RestControllerAdvice
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(FoodNotFoundException.class)
    ProblemDetail handleNotFound(FoodNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(FoodNameConflictException.class)
    ProblemDetail handleNameConflict(FoodNameConflictException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}
