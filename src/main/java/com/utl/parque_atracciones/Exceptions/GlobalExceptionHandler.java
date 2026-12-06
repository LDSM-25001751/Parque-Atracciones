package com.utl.parque_atracciones.Exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Reglas de negocio y errores de los procedimientos (SIGNAL 45000)
    @ExceptionHandler(ValidacionException.class)
    public ResponseEntity<Map<String, Object>> validacion(ValidacionException e) {
        return respuesta(HttpStatus.BAD_REQUEST, List.of(e.getMessage()));
    }

    // Registro que no existe o está dado de baja
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> noEncontrado(RecursoNoEncontradoException e) {
        return respuesta(HttpStatus.NOT_FOUND, List.of(e.getMessage()));
    }

    // Validaciones del DTO (@NotBlank, @Size, @Pattern...)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> datosInvalidos(MethodArgumentNotValidException e) {
        List<String> errores = e.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getField() + ": " + f.getDefaultMessage())
                .toList();
        return respuesta(HttpStatus.BAD_REQUEST, errores);
    }

    // JSON mal escrito o fecha con formato incorrecto
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> jsonInvalido(HttpMessageNotReadableException e) {
        return respuesta(HttpStatus.BAD_REQUEST,
                List.of("El cuerpo de la petición no es un JSON válido (las fechas van como yyyy-MM-dd)"));
    }

    // Por ejemplo /api/personas/abc en lugar de un número
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>> tipoIncorrecto(MethodArgumentTypeMismatchException e) {
        return respuesta(HttpStatus.BAD_REQUEST,
                List.of("El valor '" + e.getValue() + "' no es válido para el parámetro '" + e.getName() + "'"));
    }

    // Errores de MySQL que no son validaciones: procedimiento inexistente, sin conexión, SQL mal escrito
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Map<String, Object>> baseDeDatos(DataAccessException e) {
        log.error("Error de base de datos", e);
        return respuesta(HttpStatus.INTERNAL_SERVER_ERROR,
                List.of("Error de base de datos: " + e.getMostSpecificCause().getMessage()));
    }

    // Cualquier otro error inesperado (NullPointerException, etc.)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> inesperado(Exception e) {
        // Los errores propios de Spring (405, 415, 404 de ruta...) conservan su código
        if (e instanceof ErrorResponse er) {
            String detalle = er.getBody().getDetail() != null ? er.getBody().getDetail() : e.getMessage();
            return respuesta(er.getStatusCode(), List.of(detalle));
        }
        log.error("Error inesperado", e);
        return respuesta(HttpStatus.INTERNAL_SERVER_ERROR,
                List.of("Error inesperado: " + e.getMessage()));
    }

    private ResponseEntity<Map<String, Object>> respuesta(HttpStatusCode estado, List<String> errores) {
        Map<String, Object> cuerpo = new LinkedHashMap<>();
        cuerpo.put("estado", estado.value());
        cuerpo.put("errores", errores);
        return ResponseEntity.status(estado).body(cuerpo);
    }
}
