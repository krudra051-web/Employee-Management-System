package m.jsp.Employee.Management.System.Controller;
// REST APIs are created in controller layer .
// Controller handles incoming http requests from clients such as postman or frontend app.
// Controller recieves request and calls service layer to process the request.

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import m.jsp.Employee.Management.System.Entity.Employee;
import m.jsp.Employee.Management.System.ResponseStructure.ResponseStructure;
import m.jsp.Employee.Management.System.service.EmployeeService;
import m.jsp.Employee.Management.System.dto.EmployeeRequest;
import jakarta.validation.Valid;


@RestController
public class EmployeeController {
	private final EmployeeService employeeService;

	// Constructor injection
	public EmployeeController(EmployeeService employeeService) {
		super();
		this.employeeService = employeeService;
	}
	
	// Add a Employee
	
	@PostMapping("/api/employee")
	public ResponseEntity<ResponseStructure<Employee>> addEmployee(@Valid @RequestBody EmployeeRequest request) {
		 Employee e =employeeService.saveEmployee(request);
		 ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
		 rs.setStatuscode(HttpStatus.CREATED);
		 rs.setMessage("Employee record saved successfully ");
		 rs.setData(e);
		 return new ResponseEntity<ResponseStructure<Employee>>(rs, HttpStatus.CREATED);
		
	}
	
	// Add multiple Employees
	@PostMapping("/api/employee/all")
	public ResponseEntity<ResponseStructure<List<Employee>>> addAllEmployees(@Valid @RequestBody List<EmployeeRequest> request ) {
		List<Employee> list =  employeeService.saveAllEmployee(request);
		ResponseStructure<List<Employee>> rs= new ResponseStructure<List<Employee>>();
		rs.setStatuscode(HttpStatus.CREATED);
		rs.setMessage("All employees saved successfully");
		rs.setData(list);
		return new ResponseEntity<ResponseStructure<List<Employee>>>(rs, HttpStatus.CREATED);
	}
	
	
	// Get All employees
	@GetMapping("/api/employee/all")
	public ResponseEntity<ResponseStructure<List<Employee>>> getAllEmployees(){
		 List<Employee> list =  employeeService.getAllEmployees();
		 ResponseStructure<List<Employee>> rs = new ResponseStructure<List<Employee>>();
		 rs.setMessage("All employees fetched successfully");
		 rs.setStatuscode(HttpStatus.OK);
		 rs.setData(list);
		 return new ResponseEntity<ResponseStructure<List<Employee>>>(rs, HttpStatus.OK);
	}
	
	// Get employee by id
	@GetMapping("/api/employee/{id}")
	public ResponseEntity<ResponseStructure<Employee>> getById(@PathVariable Long id) {
	    Employee emp =  employeeService.getEmployeeById(id);
	    ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
	    rs.setData(emp);
	    rs.setMessage("Employee record fetched successfully");
	    rs.setStatuscode(HttpStatus.OK);
	    return new ResponseEntity<ResponseStructure<Employee>>(rs,HttpStatus.OK);
		
	}
	// update employee
	@PutMapping("/api/employee")
	public ResponseEntity<ResponseStructure<Employee>> updateEmployee( @Valid @RequestBody EmployeeRequest request) {
		Employee emp =employeeService.updateEmployee(request);
		ResponseStructure<Employee> rs = new ResponseStructure<>();
		rs.setMessage("Employee record update successfully");
		rs.setStatuscode(HttpStatus.CREATED);
		rs.setData(emp);
		return new ResponseEntity<ResponseStructure<Employee>>(rs, HttpStatus.CREATED);
	}
	
	// update employee by id
	@PutMapping("/api/employee/{id}")
	public ResponseEntity<ResponseStructure<Employee>> updateEmployeeById(@Valid @RequestBody EmployeeRequest request , @PathVariable Long id) {
		Employee emp = employeeService.updateEmployeeById(request, id);
		ResponseStructure<Employee> rs = new ResponseStructure<>();
		rs.setData(emp);
		rs.setMessage("Employee updated successfully");
		rs.setStatuscode(HttpStatus.CREATED);
		return new ResponseEntity<ResponseStructure<Employee>>(rs, HttpStatus.CREATED);
	}
	
	// delete employee by id
	@DeleteMapping("/api/employee/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteEmployee(@PathVariable Long id) {
		 employeeService.deleteEmployee(id);
		 ResponseStructure<String> rs = new ResponseStructure<String>();
		 rs.setData("Success");
		 rs.setMessage("Employee Deleted Successfully");
		 rs.setStatuscode(HttpStatus.OK);
		 return new ResponseEntity<ResponseStructure<String>>(rs, HttpStatus.OK);
	}
	
	// delete all employee
	@DeleteMapping("/api/employee/all")
	public ResponseEntity<ResponseStructure<String>> deleteAllEmployees() {
		employeeService.deleteAllEmployees();
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setMessage("All Employees deleted successfully");
		rs.setStatuscode(HttpStatus.OK);
		rs.setData("Success");
		return new ResponseEntity<ResponseStructure<String>>(rs, HttpStatus.OK);
	}
	
	// search by first name
	@GetMapping("api/employee/search/name/{firstName}")
	public ResponseEntity<ResponseStructure<List<Employee>>> searchByFirstName(@PathVariable String firstName ){
		List<Employee> list  = employeeService.searchByFirstName(firstName);
		ResponseStructure<List<Employee>> rs = new ResponseStructure<>();
		rs.setData(list);
		rs.setMessage("Employee records searched successfully");
		rs.setStatuscode(HttpStatus.OK);
		return new ResponseEntity<ResponseStructure<List<Employee>>>(rs, HttpStatus.OK);
	}
	
	// search by email
	@GetMapping("/api/employee/search/email/{email}")
	public ResponseEntity<ResponseStructure<List<Employee>>> searchByEmail(@PathVariable String email ){
		List<Employee> list  = employeeService.searchByEmail(email);
		ResponseStructure<List<Employee>> rs = new ResponseStructure<>();
		rs.setData(list);
		rs.setMessage("Employee records searched successfully");
		rs.setStatuscode(HttpStatus.OK);
		return new ResponseEntity<ResponseStructure<List<Employee>>>(rs, HttpStatus.OK);
	}
	
	// search by department
	@GetMapping("/api/employee/search/department/{department}")
	public ResponseEntity<ResponseStructure<List<Employee>>> searchByDepartment(@PathVariable String department ){
		List<Employee> list  = employeeService.searchByDepartment(department);
		ResponseStructure<List<Employee>> rs = new ResponseStructure<>();
		rs.setData(list);
		rs.setMessage("Employee records searched successfully");
		rs.setStatuscode(HttpStatus.OK);
		return new ResponseEntity<ResponseStructure<List<Employee>>>(rs, HttpStatus.OK);
	}
	// pagination
	@GetMapping("/api/employee/pagination")
	public ResponseEntity<ResponseStructure<Page<Employee>>> getEmployeeWithPagination(@RequestParam int page , @RequestParam int size){
		Page<Employee> data =  employeeService.getEmployeewithPagination(page, size);
		ResponseStructure<Page<Employee>> rs = new ResponseStructure<>();
		rs.setData(data);
		rs.setMessage("Employee records fetched successfully with pagination");
		rs.setStatuscode(HttpStatus.OK);
		return new ResponseEntity<ResponseStructure<Page<Employee>>>(rs, HttpStatus.OK);
	}
	
	// sorting
	@GetMapping("/api/employee/sort")
	public ResponseEntity<ResponseStructure<List<Employee>>> getEmployeesWithSorting(@RequestParam String sortBy , @RequestParam String direction){
	  List<Employee> data = employeeService.getEmployeeWithSorting(sortBy, direction);
	  ResponseStructure<List<Employee>> rs = new ResponseStructure<>();
		rs.setData(data);
		rs.setMessage("Employee records fetched successfully with sorting");
		rs.setStatuscode(HttpStatus.OK);
		return new ResponseEntity<ResponseStructure<List<Employee>>>(rs, HttpStatus.OK);
	}
	
	
}


// @RestController-- to create Rest Controller. 
// @RequestMappping-- provides common endpoint (url) to every RestAPIs inside controller
// @PostMapping-- handles HTTP POST request
// @GetMapping-- handles HTTP GET request
// @Request Body-- convert json request body into java object


// @Rest Controller-- combines @Controller and @Response Body is used to convert APIs reponse into json format.

// @Request Body-- Binds the request body with method parameter in controller 
// When postman sends request with json request body . Spring convert this json into
// java object. This is called deserialization.

// @Valid-- tells the spring to validate the incoming request before executing controller method.
// If validation fails, HTTP 400 (bad request) means not valid request .it is client error.
// Client must send compelete request required by API.

// When database constraints are voilated by client like duplicate primary key or duplicate values in unique column
// then client get Internal server error.