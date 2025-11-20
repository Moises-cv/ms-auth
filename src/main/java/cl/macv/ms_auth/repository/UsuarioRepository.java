package cl.macv.ms_auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.macv.ms_auth.model.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository <UsuarioEntity, String> {
    /**
     * Busca un usuario por su nombre de usuario.
     *
     * @param username identificador unico para el login
     * @return contenedor opcional con el usuario si existe
     */
    Optional<UsuarioEntity> findByUsername(String username);

    /**
     * Verifica existencia por correo electronico, util para validar registros nuevos.
     *
     * @param email correo a evaluar
     * @return {@code true} si ya hay un usuario registrado con ese email
     */
    boolean existsByEmail(String email);

    /**
     * Comprueba si el nombre de usuario ya esta tomado.
     *
     * @param username nombre a verificar
     * @return {@code true} cuando el username ya se encuentra persistido
     */
    boolean existsByUsername(String username);
}