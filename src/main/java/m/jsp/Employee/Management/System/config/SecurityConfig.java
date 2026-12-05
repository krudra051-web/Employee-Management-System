package m.jsp.Employee.Management.System.config;

import java.util.List;

// Spring security configuration class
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
	// Security Filter chain controls Api access based on roles and authenticate.
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable()).cors(cors -> cors.configurationSource(corsConfigurationSource()))
				.authorizeHttpRequests(auth -> auth
						// Registration is public can be accessed by all users.(new users)
						.requestMatchers("/api/auth/**").permitAll()
						// User role can only access GET employees APIs
						.requestMatchers(HttpMethod.GET, "/api/employee/**").hasAnyRole("ADMIN", "USER")
						// Admin role can access all APIs in employee controller
						.requestMatchers("/api/employee/**").hasRole("ADMIN").anyRequest().authenticated())
				.httpBasic(basic -> {
				});

		return http.build();
	}

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();

		configuration.setAllowedOrigins(List.of("http://localhost:5173"));

		configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

		configuration.setAllowedHeaders(List.of("Authorization", "Content-Type"));

		configuration.setAllowCredentials(true);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

		source.registerCorsConfiguration("/**", configuration);

		return source;

	}

	// Login Password Encryption using BCrypt. (called internally by
	// PasswordEncoder)
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(); // returns password encoder type output
	}
}

// Spring security makes APIs endpoints secure which cannot be accessed without authentication
// Spring security blocks the requests if made without autentication and returns 401 unauthroized.
// Spring security uses security filter chain to secure the application/

// BCrypt--is password encoder used to  performs password encryption. It converts original password into secure hash and store in database.
// During login, Spring security verifies the entered password against that hash.

// PasswordEncoder is predefined interface which provides encode(orignial password) to encode the password using BCrypt
// matches(orignal pass , encoded password) to verify original password with encoded password(stored BCrypt hash).
// matches() returns true when entered password matches the stored BCrypt hash.then only 
// user will be allowed to login in into the application.
