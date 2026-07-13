package pe.edu.pucp.gtics.gameshop4.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<HashMap<String, Object>> manejarJsonInvalido(
            HttpMessageNotReadableException exception) {

        HashMap<String, Object> response = new HashMap<>();
        response.put("result", "error");
        response.put("msg", "parámetros incorrectos");

        return ResponseEntity.badRequest().body(response);
    }
}
