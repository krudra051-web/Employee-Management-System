package m.jsp.Employee.Management.System.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import m.jsp.Employee.Management.System.Entity.Employee;
import m.jsp.Employee.Management.System.Exception.EmployeeNotFoundException;
import m.jsp.Employee.Management.System.Exception.EmptyEmployeeTableException;
import m.jsp.Employee.Management.System.Exception.NullEmployeeIDException;
import m.jsp.Employee.Management.System.dto.EmployeeRequest;
import m.jsp.Employee.Management.System.repository.EmployeeRepository;


@Service
public class EmployeeService {
	// reference of employeeRepository interface for which Spring provides the object through the constructor
     private final EmployeeRepository employeeRepository;

     // Constructor Injection-- for proxy implementation  at runtime
	 public EmployeeService(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	 }
	 
	 // Add Employee using repository methods            (DTO-Entity mapping)
	 public Employee saveEmployee(EmployeeRequest request) {// takes DTO Object
		 Employee employee  = new Employee();
		 employee.setFirstName(request.getFirstName());// copies DTO properties into entity
		 employee.setLastName(request.getLastName());
		 employee.setEmail(request.getEmail());
		 employee.setDepartment(request.getDepartment());
		 employee.setSalary(request.getSalary());
		 return employeeRepository.save(employee);// save employee record in table and return the saved emp object
	 }
     
	 // Add all employee using repository method
	 public List<Employee> saveAllEmployee(List<EmployeeRequest> request){
		  List<Employee> employees = new ArrayList<Employee>();
		  for(EmployeeRequest e : request) {
			  Employee employee = new Employee();
			  employee.setFirstName(e.getFirstName());// copies DTO properties into entity
		      employee.setLastName(e.getLastName());
			 employee.setEmail(e.getEmail());
			 employee.setDepartment(e.getDepartment());
		     employee.setSalary(e.getSalary());
		     employees.add(employee);
		  }
		    return employeeRepository.saveAll(employees);
	 }
	 
	 
	 // Get All Employees using repository methods
	 public List<Employee> getAllEmployees(){
		 return employeeRepository.findAll(); // retrieves all employee records from table and returns as list of emp objects
	 }
	 
	 // Get Employee By Id
	 public Employee getEmployeeById(Long id) {
		     Optional<Employee> opt =  employeeRepository.findById(id);
		     if(opt.isPresent()) {
		    	 return opt.get();
		     }
		     else
		     {
		    	 throw new EmployeeNotFoundException("Employee not found with ID :"+ id);
		     }
	 }
	 
	 // Update Employee
	 public Employee updateEmployee(EmployeeRequest request) {
		 Employee newemployee  = new Employee();
		 newemployee.setId(request.getId());
		 newemployee.setFirstName(request.getFirstName());// copies DTO properties into entity
		 newemployee.setLastName(request.getLastName());
		 newemployee.setEmail(request.getEmail());
		 newemployee.setDepartment(request.getDepartment());
		 newemployee.setSalary(request.getSalary());
		 if(newemployee.getId()==null) {
			 throw new NullEmployeeIDException("Id must be present to update the fields");
		 }
		  Optional<Employee> opt = employeeRepository.findById(newemployee.getId());
		  if(opt.isPresent()) {
			  return employeeRepository.save(newemployee);  // to update record with new employee
			  
		  }
		  else {
			 throw new EmployeeNotFoundException("Employee not found with ID :"+ newemployee.getId());
		  }
	 }
	 
	 
	 // Update Employee by Id
	 public Employee updateEmployeeById(EmployeeRequest request , Long id) {
		   Optional<Employee> opt  =employeeRepository.findById(id);
		  if(opt.isPresent()) {
			    Employee existingEmployee = opt.get();       // get existing employee from DB and update fields
			    existingEmployee.setFirstName(request.getFirstName());
			    existingEmployee.setLastName(request.getLastName());
			    existingEmployee.setDepartment(request.getDepartment());
			    existingEmployee.setEmail(request.getEmail());
			    existingEmployee.setSalary(request.getSalary());
			    return employeeRepository.save(existingEmployee); // save or persist existing employee   
		  }
		  else {
			  throw new EmployeeNotFoundException("Employee not found with ID :"+ id);
     	  }	 
	 }
	 
	    
	 // Delete Employee by Id
	 public void deleteEmployee(Long id) {
		 Optional<Employee> opt = employeeRepository.findById(id);
		 if(opt.isPresent()) {
			 employeeRepository.delete(opt.get());
	
		 }
		 else {
		       throw new EmployeeNotFoundException("Employee not found with ID :"+ id);

		 }
	}
	 
	 // Delete All Employees
	 
	 public void deleteAllEmployees() {
		 List<Employee> list =employeeRepository.findAll();
		 if(!list.isEmpty()) {
		 employeeRepository.deleteAll();	 
		 }
		 else {
			 throw new EmptyEmployeeTableException("Employee table is empty...");
		 }
	  } 
	 
	 // Search by first name
	 public List<Employee> searchByFirstName(String firstName){
		 Optional<List<Employee>> opt =  employeeRepository.findByFirstNameIgnoreCase(firstName);// abstract method declared in employeeRepository interface
		 if(opt.isPresent()) {
			     return opt.get();
	
		 }
		 else {
		       throw new EmployeeNotFoundException("Employee not found");

		 }
	 }
	 // Search by department
	 public List<Employee> searchByDepartment(String department){
		Optional<List<Employee>> opt = employeeRepository.findByDepartmentIgnoreCase(department);// repository automatically generates query to perform the operation
		 if(opt.isPresent()) {
		     return opt.get();

	 }
	 else {
	       throw new EmployeeNotFoundException("Employee not found");

	 }
	 } 
	 // Search by email
	 public List<Employee> searchByEmail(String department){
		 Optional<List<Employee>> opt = employeeRepository.findByEmailIgnoreCase(department);
		 if(opt.isPresent()) {
			return opt.get();
		 }
		 else {
			 throw new EmployeeNotFoundException("Employee not found");

		 }
	 }
	 
	 // Pagination and Sorting-- 
	 
	 public Page<Employee> getEmployeewithPagination(int page, int size){
	   Pageable  pageable = PageRequest.of(page, size);// creates pagination information
	   return employeeRepository.findAll(pageable);  // retrieve employees based on pagination information.
	 }
	 
	 public List<Employee> getEmployeeWithSorting(String sortBy , String direction){
		 Sort sort = direction.equalsIgnoreCase("desc")?Sort.by(sortBy).descending()
				                                       :Sort.by(sortBy).ascending();
		 return employeeRepository.findAll(sort);// fetched records in sorted format.
	 }
}








// @Service-- marks the class as spring managed component for object creation and DI. (service layer component)
// Service layer is responsible for implementing business logic to process the request in application. It provides different services in application
// which are triggered based on the request.
// It is intermediate layer between Controller and Repository.
// Inside service layer, we call repository methods of Jpa repository to perform database operations using repository layer.
// It handles application rule.(For each request, correct service should trigger )
// Each service will further interact with repository layer for persistence operations.

// employeeservice.saveEmployee(employee) is a service operation in application based on the request.
// It interacts with repository layer which perform database operations(CRUD) using JPA Repository methods.



// employeeRepository.save(employee) is database operation to save emp records in database which 
// is performed when the particular service is called..


// Pagination and sorting
// Pagination is the concept of fetching record from database in smaller groups.
// page-- specifies page number (starts from zero)
// size-- speicifies number of records(employees) per page
// pageRequest.of(0,5)--- return 5 employees on page number 0.(return first 5 employees)


// Sorting is the concept of arranging records in either descending or ascending based on the properites
// We use Sort.By(sortby) -- sortby specifies sorting attribute based on which sorting is performed.
// with this use ascending() or descending() for sorting order.
// Sort.By() return Sort() type result.


