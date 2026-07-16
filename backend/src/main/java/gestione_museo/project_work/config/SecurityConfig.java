package gestione_museo.project_work.config;

import gestione_museo.project_work.security.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {




        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .authorizeHttpRequests(auth -> auth

                        //PUBBLICO
                        .requestMatchers(
                                "/auth/**",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html"
                        ).permitAll()

                        //EVENTI
                        .requestMatchers(HttpMethod.GET, "/eventi/**").permitAll()
                        .requestMatchers("/eventi/**").hasAuthority("ADMIN")

                        //UTENI
                        .requestMatchers("/utenti/**").hasAuthority("ADMIN")

                        //PRENOTAZIONI
                        .requestMatchers("/prenotazioni/**").authenticated()

                        //RECENSIONI
                        .requestMatchers(HttpMethod.GET, "/recensioni/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/recensioni/**").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/recensioni/**").hasAuthority("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/recensioni/**").hasAuthority("ADMIN")

                        //ADMIN
                        .requestMatchers(HttpMethod.GET, "/admin/**").hasAuthority("ADMIN")
                        .requestMatchers("/admin/**").hasAuthority("ADMIN")
                        .requestMatchers("/utenti/admin").hasAuthority("ADMIN")
                        .requestMatchers("/eventi/admin/**").hasAuthority("ADMIN")
                        .requestMatchers("/prenotazioni/admin/**").hasAuthority("ADMIN")

                        //DASHBOARD
                        .requestMatchers("/dashboard/**").hasAuthority("ADMIN")

                        //RESTO
                        .anyRequest().authenticated()

                )
                .httpBasic(Customizer.withDefaults())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);


        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }


    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(List.of("http://localhost:4200"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return source;
    }
}

