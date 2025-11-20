package cl.macv.ms_auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    /**
     * Configura la cadena de filtros de seguridad HTTP.
     *
     * - Desactiva CSRF porque la API es stateless.
     * - Permite el acceso anonimo a los endpoints de registro/login y consola H2.
     * - Marca la sesion como STATELESS para evitar almacenamiento de estado en servidor.
     * - Habilita autenticacion HTTP Basic con configuracion por defecto.
     * - Deshabilita los frame options para que la consola H2 funcione en el navegador.
     */
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/registro", "/auth/login").permitAll()
                .requestMatchers("/h2-console/**").permitAll()
                .anyRequest().permitAll()
            )
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .httpBasic(Customizer.withDefaults());

        http.headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }

}
