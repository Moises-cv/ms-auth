package cl.macv.ms_auth.exception;

import lombok.Getter;

@Getter
public class ErrorNegocioException extends RuntimeException {

    /**
     * Crea una excepción de negocio con el mensaje que se propagará hasta
     * {@link GlobalExceptionHandler#handleBusiness(ErrorNegocioException)}.
     *
     * @param mensaje descripcion legible de la regla de negocio infringida
     */
    public ErrorNegocioException(String mensaje) {
        super(mensaje);
    }

}