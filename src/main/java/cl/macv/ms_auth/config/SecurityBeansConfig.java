package cl.macv.ms_auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Define beans relacionados con la seguridad de la aplicación.
 */
@Configuration
public class SecurityBeansConfig {

    /**
     * Provee un {@link PasswordEncoder} basado en BCrypt para asegurar las contraseñas.
     * @return instancia de {@link BCryptPasswordEncoder}
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
