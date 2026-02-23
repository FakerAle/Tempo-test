package org.project.tempo.tempo.infrastructure.transaction.config.config;

import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.project.tempo.tempo.infrastructure.transaction.adapter.in.dto.ResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Hidden
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> reponse400(MethodArgumentNotValidException ex){
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err -> {
            String field = ((FieldError) err).getField();
            errors.put(field, err.getDefaultMessage());
        });
        ResponseDTO responseDTO = new ResponseDTO(
                400,
                errors
        );
        return ResponseEntity.status(400).body(responseDTO);
    }

    @ExceptionHandler(InternalError.class)
    public ResponseEntity<Object> response500(InternalError ie){
        ResponseDTO responseDTO = new ResponseDTO(
                500,
                ie.getMessage()
        );
        return ResponseEntity.status(500).body(responseDTO);
    }
}
