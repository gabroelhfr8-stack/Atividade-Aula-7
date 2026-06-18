package com.aula7.gestaoalunos2026.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResorceNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ResorceNotFoundException(String message) {
        super(message);
    }
    
    
}
