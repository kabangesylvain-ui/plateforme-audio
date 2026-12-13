package com.plateforme.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			.cors(cors -> {}) // Active la configuration CORS (définie dans CorsConfig.java)
			.csrf(csrf -> csrf.disable()) // Désactive CSRF (pour les API REST)
			.authorizeHttpRequests(auth -> auth
				.requestMatchers("/api/books/audio/**").permitAll() // <-- Autorise l'accès public aux audios
				.anyRequest().authenticated() // Toutes les autres requêtes doivent être authentifiées
			)
			.oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> {})); // Active la validation JWT (Keycloak)
		return http.build();
	}
}