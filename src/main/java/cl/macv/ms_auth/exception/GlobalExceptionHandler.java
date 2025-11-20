package cl.macv.ms_auth.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    /**
     * Gestiona los errores de Bean Validation generados al bindear {@link cl.macv.ms_auth.dto.RegistroRequest}.
     * Recorre {@link MethodArgumentNotValidException#getBindingResult()} para construir un mapa campo-mensaje
     * que se devuelve con codigo 400 mediante {@link ResponseEntity#badRequest()}.
     */
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errores.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errores);
    }

    @ExceptionHandler(ErrorNegocioException.class)
    /**
     * Intercepta las excepciones de negocio lanzadas por la capa de servicio.
     * Usa {@link ResponseEntity#status(HttpStatus)} para retornar HTTP 409 con el mensaje expuesto por
     * {@link ErrorNegocioException#getMessage()} bajo la clave "error".
     */
    public ResponseEntity<Map<String, String>> handleBusiness(ErrorNegocioException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    /**
     * Captura violaciones de integridad provenientes de JPA (duplicados, restricciones not-null, claves foraneas).
     * Responde con {@link HttpStatus#CONFLICT} utilizando {@link ResponseEntity#status(HttpStatus)} y un mensaje
     * predefinido para el cliente.
     */
    public ResponseEntity<Map<String, String>> handleDataIntegrity(DataIntegrityViolationException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("error", "Los datos ya existen o violan una restricción de integridad");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

}
