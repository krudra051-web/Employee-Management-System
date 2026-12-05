package m.jsp.Employee.Management.System.Exception;

// Global Exception Handling---
// Centralized exception handling for all rest controllers. instead of using try-catch blocks in every
// controller methods/
// It helps to provide customize error response to clients when exception occurs.
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	// Handle EmployeeNotFoundException
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleEmployeeNotFound(EmployeeNotFoundException ex) {
		Map<String, Object> error = new HashMap<String, Object>();
		error.put("message", ex.getMessage());
		error.put("status", 400);
		return new ResponseEntity<Map<String, Object>>(error, HttpStatus.BAD_REQUEST);
	}

	// Handle EmptyEmployeeException
	@ExceptionHandler(EmptyEmployeeTableException.class)
	public ResponseEntity<Map<String, Object>> handleEmptyEmployeeResponse(EmptyEmployeeTableException et) {
		Map<String, Object> error = new HashMap<String, Object>();
		error.put("message", et.getMessage());
		error.put("status", 400);
		return new ResponseEntity<Map<String, Object>>(error, HttpStatus.BAD_REQUEST);
	}
	// Handle NullEmployeeIDException

	@ExceptionHandler(NullEmployeeIDException.class)
	public ResponseEntity<Map<String, Object>> handleNullEmployeeId(NullEmployeeIDException ne) {
		Map<String, Object> error = new HashMap<String, Object>();
		error.put("message", ne.getMessage());
		error.put("status", 400);
		return new ResponseEntity<Map<String, Object>>(error, HttpStatus.BAD_REQUEST);
	}

	// Handle Validation Exceptions (To validate Request body values )
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleNotValidErrors(MethodArgumentNotValidException nv) {

		Map<String, Object> errors = new HashMap<String, Object>();
		nv.getBindingResult().getFieldErrors().forEach(error -> {
			errors.put(error.getField(), error.getDefaultMessage());
		});

		Map<String, Object> response = new HashMap<String, Object>();
		response.put("message", "Validation failed due to invalid request");
		response.put("status", 400);
		response.put("errors", errors);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.BAD_REQUEST);
	}

	// To validate Sorting parameters (Request params)
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex) {
		Map<String, Object> error = new HashMap<>();
		error.put("message", ex.getMessage());
		error.put("status", 400);
		return new ResponseEntity<Map<String, Object>>(error, HttpStatus.BAD_REQUEST);
	}

}

// @RestControllerAdvice-- marks the class as global exception handler for rest controllers
// @Exception Handler-- to speify the exception handled by method.

// We can handle exception using @ExceptionHanlder which takes attribute as class type where
// we specify exception class with .class extension
// This is method level annotation used over handler method which acceptes exception type parameter.
// To return error message and Http status , we can use response entity to customize the response.

// Handling exceptions are much needed otherwise it will lead to Internal Server erro (status 500).
// We have to handle every exception of service layer and controller layer in global handler
// and send BadRequest 400 to client with error messgae.
