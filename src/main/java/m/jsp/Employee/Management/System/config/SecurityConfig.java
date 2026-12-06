
package m.jsp.Employee.Management.System.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {

	// Security Filter Chain
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())

				.cors(cors -> cors.configurationSource(corsConfigurationSource()))

				.authorizeHttpRequests(auth -> auth

						// Registration and authentication APIs are public
						.requestMatchers("/api/auth/**").permitAll()

						// USER and ADMIN can access GET employee APIs
						.requestMatchers(HttpMethod.GET, "/api/employee/**").hasAnyRole("ADMIN", "USER")

						// Only ADMIN can access other employee APIs
						.requestMatchers("/api/employee/**").hasRole("ADMIN")

						// All other requests require authentication
						.anyRequest().authenticated())

				.httpBasic(basic -> {
				});

		return http.build();
	}

	// CORS Configuration
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

		CorsConfiguration configuration = new CorsConfiguration();

		// Allowed frontend origins
		configuration.setAllowedOrigins(
				List.of("http://localhost:5173", "https://employee-management-system-git-main-jsp-0ff4.vercel.app",
						"https://employee-management-system-jsp-0ff4.vercel.app"));

		// Allowed HTTP methods
		configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

		// Allowed request headers
		configuration.setAllowedHeaders(List.of("Authorization", "Content-Type"));

		// Allow Basic Authentication credentials
		configuration.setAllowCredentials(true);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

		source.registerCorsConfiguration("/**", configuration);

		return source;
	}

	// BCrypt Password Encoder
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
