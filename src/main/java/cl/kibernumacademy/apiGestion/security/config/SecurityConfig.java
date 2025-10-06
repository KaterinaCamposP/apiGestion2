package cl.kibernumacademy.apiGestion.security.config;

// Manejador centralizado para respuestas 401/403 en formato JSON.
import cl.kibernumacademy.apiGestion.security.exception.SecurityExceptionHandler;
// Filtro que valida el JWT en cada request y establece la autenticación en el contexto.
import cl.kibernumacademy.apiGestion.security.filter.JwtAuthenticationFilter;
// Propiedades externas de seguridad (secret, issuer, TTLs, CORS, etc.).
import cl.kibernumacademy.apiGestion.security.jwt.JwtProperties;
import java.time.Duration;
import java.util.List;
// Anotaciones de configuración y definición de beans.
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import cl.kibernumacademy.apiGestion.security.repository.UserAccountRepository;

/**
 * Configuración principal de Spring Security.
 *
 * Objetivos clave:
 * - Autenticación stateless con JWT (sin sesiones de servidor).
 * - Reglas de autorización por método HTTP y ruta (rol USER/ADMIN).
 * - CORS configurable desde propiedades.
 * - Manejo consistente de errores 401/403.
 * - Compatibilidad con H2 console en desarrollo.
 */
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    // Filtro que procesa el header Authorization: Bearer <token>.
    private final JwtAuthenticationFilter jwtFilter;
    // Propiedades (security.jwt.*, security.cors.*, etc.).
    private final JwtProperties props;
    // EntryPoint/AccessDeniedHandler personalizados para 401 y 403.
    private final SecurityExceptionHandler securityExceptionHandler;

    // Inyección por constructor de dependencias necesarias para la configuración.
    public SecurityConfig(JwtAuthenticationFilter jwtFilter, JwtProperties props,
            SecurityExceptionHandler securityExceptionHandler) {
        this.jwtFilter = jwtFilter;
        this.props = props;
        this.securityExceptionHandler = securityExceptionHandler;
    }

    // Encoder de contraseñas. BCrypt es un estándar seguro y recomendado.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Expone el AuthenticationManager que construye Spring a partir de la
    // configuración.
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    /**
     * Cadena de filtros y reglas de seguridad HTTP.
     * - Desactiva CSRF porque trabajamos con tokens (no cookies).
     * - Sesión STATELESS: no se guarda estado del usuario en servidor.
     * - CORS según configuración.
     * - Manejo de errores con nuestro handler.
     * - Reglas de autorización para /api/usuarios /api/productos y apertura de /api/auth/** y H2.
     * - Inserta el filtro JWT antes del de username/password.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(securityExceptionHandler)
                        .accessDeniedHandler(securityExceptionHandler))
                // Permite iframes para poder abrir la consola H2 en dev.
                .headers(headers -> headers.frameOptions(frame -> frame.disable())) // for H2 console

                .authorizeHttpRequests(auth -> auth
                        // Endpoints públicos (login/registro/refresh y consola H2).
                        .requestMatchers("/api/auth/**", "/h2-console/**").permitAll()

                        // // ================= USUARIOS =================
                        .requestMatchers(HttpMethod.GET, "/api/usuarios/**").hasAnyRole("USER", "ADMIN") // Usuarios y
                                                                                                         // admin pueden
                                                                                                         // ver
                        .requestMatchers(HttpMethod.POST, "/api/usuarios/**").hasRole("ADMIN") // Crear usuarios: admin
                        .requestMatchers(HttpMethod.PUT, "/api/usuarios/**").hasRole("ADMIN") // Editar usuarios
                        .requestMatchers(HttpMethod.DELETE, "/api/usuarios/**").hasRole("ADMIN") // Eliminar usuarios

                        // ================= PRODUCTOS =================
                        .requestMatchers(HttpMethod.GET, "/api/productos/**").hasAnyRole("USER", "ADMIN") // Usuarios y
                                                                                                         // admin pueden
                                                                                                         // ver
                        .requestMatchers(HttpMethod.POST, "/api/productos/**").hasRole("ADMIN") // Crear productos: admin
                        .requestMatchers(HttpMethod.PUT, "/api/productos/**").hasRole("ADMIN") // Editar productos
                        .requestMatchers(HttpMethod.DELETE, "/api/productos/**").hasRole("ADMIN") // Eliminar productos

                        // Cualquier otra request necesita autenticación
                        .anyRequest().authenticated())

                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(UserAccountRepository repo) {
        return username -> repo.findByUsername(username)
                .map(ua -> User.withUsername(ua.getUsername())
                        .password(ua.getPassword())
                        .authorities(ua.getRoles().stream().map(Enum::name).toArray(String[]::new))
                        .disabled(!ua.isEnabled())
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        List<String> origins = props.getCors().getAllowedOrigins();
        if (origins != null && !origins.isEmpty()) {
            config.setAllowedOrigins(origins);
        } else {
            config.addAllowedOriginPattern("*");
        }
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        config.setAllowCredentials(false);
        config.setMaxAge(Duration.ofHours(1));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
