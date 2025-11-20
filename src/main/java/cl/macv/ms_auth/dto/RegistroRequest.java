package cl.macv.ms_auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Payload de entrada para el endpoint de registro de usuarios.
 *
 * Los componentes del record incluyen validaciones Bean Validation para garantizar
 * que los microservicios consumidores entreguen datos completos y con formato correcto
 * antes de invocar la capa de servicio.
 * 
 * Estas validaciones se activaran mediante la anotacion @Valid en la capa del controlador
 */
public record RegistroRequest(
    @NotBlank(message = "El nombre es obligatorio")
    String nombre,

    @NotBlank(message = "El apellido es obligatorio")
    String apellido,

    @Size(min = 4, max = 30, message = "El username debe tener entre 4 y 30 caracteres")
    @NotBlank(message = "El usuario es obligatorio")
    String username,

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no tiene un formato válido")
    String email,

    @Size(min = 8, max = 12, message = "La contraseña debe tener entre 8 y 12 caracteres")
    @NotBlank(message = "La contraseña es obligatorio")
    String password) {
}