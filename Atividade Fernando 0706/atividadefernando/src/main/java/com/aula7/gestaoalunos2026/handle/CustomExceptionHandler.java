package com.aula7.gestaoalunos2026.handle;

import com.aula7.gestaoalunos2026.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import java.util.Date;

@ControllerAdvice
@RestController
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

@ExceptionHandler(Exception.class)
public ResponseEntity<ExceptionResponse> handleAllExceptions(Exception ex, WebRequest request) {
ExceptionResponse resposta = new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false));


return new ResponseEntity<>(resposta, HttpStatus.INTERNAL_SERVER_ERROR);
}

@ExceptionHandler(RequisicaoInvalidaException.class)
public ResponseEntity<ExceptionResponse> handleBadRequest(Exception ex, WebRequest request) {
ExceptionResponse resposta = new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false));

return new ResponseEntity<>(resposta, HttpStatus.BAD_REQUEST);

}

@ExceptionHandler(AcessoNaoAutorizadoException.class)
public ResponseEntity<ExceptionResponse> handleUnauthorized(Exception ex, WebRequest request) {
ExceptionResponse resposta = new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false));


return new ResponseEntity<>(resposta, HttpStatus.UNAUTHORIZED);

}

}
