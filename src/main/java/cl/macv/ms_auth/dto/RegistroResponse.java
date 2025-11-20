package cl.macv.ms_auth.dto;

/**
 * Representa la respuesta estandar al completar un registro de usuario.
 *
 * Incluye el identificador persistido, el username asignado y el correo para que
 * consumidores de la API puedan correlacionar la creacion con futuras llamadas.
 */
public record RegistroResponse (
    String id,
    String username,
    String email
) {}
