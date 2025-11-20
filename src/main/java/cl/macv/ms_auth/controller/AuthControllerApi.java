package cl.macv.ms_auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import cl.macv.ms_auth.dto.RegistroRequest;
import cl.macv.ms_auth.dto.RegistroResponse;
import jakarta.validation.Valid;

@RequestMapping("/v1/ms-auth")
public interface AuthControllerApi {

    @PostMapping("/registro")
    public ResponseEntity<RegistroResponse> registrarUsuario (
        @Valid
        @RequestBody
        RegistroRequest registroRequest
    );

}