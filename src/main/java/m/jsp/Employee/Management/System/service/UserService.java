package m.jsp.Employee.Management.System.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import m.jsp.Employee.Management.System.Entity.User;
import m.jsp.Employee.Management.System.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;

	// Constructor Injection --- Spring injects proxy implementation for the
	// interfaces at runtime
	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	// User Registration or add user
	public User registerUser(String username, String password) {
		// check user exists or not. if exists then throw exception . if not store in
		// DB.

		// password validation
		if (password == null || password.length() < 8) {
			throw new IllegalArgumentException("Password must contain at least 8 characters!");
		}
		if (userRepository.existsByUsername(username)) {
			throw new IllegalArgumentException("Username already exists");
		}

		User user = new User();
		user.setUsername(username);
		user.setPassword(passwordEncoder.encode(password)); // store encoded password using BCrypt in database
		user.setRole("USER"); // default role for every new user.
		return userRepository.save(user); // to store user in DB
	}

}
