package cl.macv.ms_auth.service;

import java.util.Objects;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.macv.ms_auth.dto.RegistroRequest;
import cl.macv.ms_auth.enums.Role;
import cl.macv.ms_auth.exception.ErrorNegocioException;
import cl.macv.ms_auth.model.UsuarioEntity;
import cl.macv.ms_auth.repository.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;

/**
 * Orquesta el ciclo de registro de usuarios: valida reglas de negocio, codifica contraseñas
 * y delega la persistencia al repositorio JPA.
 */
@Slf4j
@Service
public class AuthService {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;

    /**
     * Crea el servicio con sus dependencias necesarias.
     *
     * @param repository repositorio encargado de persistir usuarios
     * @param encoder codificador utilizado para asegurar contraseñas
     */
    public AuthService(UsuarioRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    /**
     * Registra un nuevo usuario validando unicidad de correo y username antes de persistirlo.
     *
     * @param registroRequest datos saneados por Bean Validation
     * @return identificador generado para el nuevo usuario
     * @throws ErrorNegocioException cuando el email o username ya existen en la base
     */
    @Transactional
    public String registrar(RegistroRequest registroRequest) {
        log.info("Iniciando registro {}", registroRequest.username());

        if (repository.existsByEmail(registroRequest.email())) {
            throw new ErrorNegocioException("Correo ya registrado!");
        }
        if (repository.findByUsername(registroRequest.username()).isPresent()) {
            throw new ErrorNegocioException("Usuario ya registrado");
        }

        // Se asegura que el builder no devuelva null (por contratos @NonNull de Spring Data); de ocurrir
        // un null, se lanza NullPointerException inmediata evitando que se propague a la capa de repositorio
        UsuarioEntity usuarioEntity = Objects.requireNonNull(UsuarioEntity.builder()
            .nombre(registroRequest.nombre())
            .apellido(registroRequest.apellido())
            .username(registroRequest.username())
            .email(registroRequest.email())
            .password(encoder.encode(registroRequest.password()))
            .rol(Role.ROLE_USER)
            .build());

        UsuarioEntity usuarioGuardado = repository.save(usuarioEntity);

        return usuarioGuardado.getId();
    }

}