package cl.macv.ms_auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import cl.macv.ms_auth.dto.RegistroRequest;
import cl.macv.ms_auth.dto.RegistroResponse;
import cl.macv.ms_auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class AuthController implements AuthControllerApi {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public ResponseEntity<RegistroResponse> registrarUsuario(@Valid RegistroRequest registroRequest) {
        log.info("Iniciando controller registro de usuario {}", registroRequest.username());

        String id = authService.registrar(registroRequest);
        log.info("Registro exitoso");

        RegistroResponse registroResponse = new RegistroResponse(id, registroRequest.username(), registroRequest.email());
        return ResponseEntity.status(HttpStatus.CREATED).body(registroResponse);
    }
}
