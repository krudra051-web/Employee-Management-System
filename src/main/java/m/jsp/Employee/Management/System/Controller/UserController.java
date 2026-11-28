package m.jsp.Employee.Management.System.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
	 @PostMapping("/register")      // storing user request body in the map .
	 public ResponseEntity<Map<String, Object>> registerUser(@RequestBody Map<String, String> request){ 
		    String username = request.get("username");  // key-"username"  value-"username value"
		    String password = request.get("password");  // key-"password" value-"password value"
		    
		     User user = userService.registerUser(username, password);
		     Map<String, Object> response = new HashMap<String, Object>();
		     response.put("message", "User Registered Successfully");
		     response.put("username", user.getUsername());
		     response.put("role", user.getRole());
		     response.put("status code", HttpStatus.CREATED);
		   return new ResponseEntity<Map<String,Object>>(response, HttpStatus.CREATED);
		   
	 }
}
