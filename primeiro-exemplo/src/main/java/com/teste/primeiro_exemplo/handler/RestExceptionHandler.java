package com.teste.primeiro_exemplo.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.teste.primeiro_exemplo.model.error.ErrorMessage;
import com.teste.primeiro_exemplo.model.exception.ResourceNotFoundException;

/**
 * utilizando o ControllerAdvice estamos informando que é o nosso controlador
 */
@ControllerAdvice
public class RestExceptionHandler {

    /**Quando utiliza <?> pode estar passando qualquer objeto
     * Ficar ouvindo o Excepetion @ExceptionHandler
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> handlerResourceNotFoundException(ResourceNotFoundException ex){
        /**
         * titulo = "Not Found", status = HttpStatu.NOT_FOUND, mensagem = ex.getMessage)
         */
        ErrorMessage error = new ErrorMessage("Not Found", HttpStatus.NOT_FOUND.value(), ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

}
