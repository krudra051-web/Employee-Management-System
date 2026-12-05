package m.jsp.Employee.Management.System.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import m.jsp.Employee.Management.System.Entity.User;
import m.jsp.Employee.Management.System.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class UserController {
	private final UserService userService;

	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}

	// to save user credentials in DB if not exists already
	@PostMapping("/register") // storing user request body in the map .
	public ResponseEntity<Map<String, Object>> registerUser(@RequestBody Map<String, String> request) {
		String username = request.get("username"); // key-"username" value-"username value"
		String password = request.get("password"); // key-"password" value-"password value"

		User user = userService.registerUser(username, password);
		Map<String, Object> response = new HashMap<String, Object>();
		response.put("message", "User Registered Successfully");
		response.put("username", user.getUsername());
		response.put("role", user.getRole()); // user-specific details
		response.put("status code", HttpStatus.CREATED);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
// returns response to user  with user-specific details after succesful registration
	}

	// return username and role of current user logged in into application.
	// it needs authentication object , it already has information of user. This can
	// be used for role based access control on features (UI permissions)in
	// frontend.
	// returns current user using authentication object (have data of authenticated
	// users)
	@GetMapping("/me")
	public ResponseEntity<?> getCurrentUser(Authentication authentication) {

		String username = authentication.getName();

		List<String> roles = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();

		return ResponseEntity.ok(Map.of("username", username, "roles", roles)); // returns user details
	}

}
