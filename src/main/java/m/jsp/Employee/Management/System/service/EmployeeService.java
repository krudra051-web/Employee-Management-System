package m.jsp.Employee.Management.System.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import m.jsp.Employee.Management.System.Entity.Employee;
import m.jsp.Employee.Management.System.Exception.EmployeeNotFoundException;
import m.jsp.Employee.Management.System.Exception.EmptyEmployeeTableException;
import m.jsp.Employee.Management.System.Exception.NullEmployeeIDException;
import m.jsp.Employee.Management.System.dto.EmployeeRequest;
import m.jsp.Employee.Management.System.dto.EmployeeResponse;
import m.jsp.Employee.Management.System.dto.EmployeeStatistics;
import m.jsp.Employee.Management.System.repository.EmployeeRepository;

@Service
public class EmployeeService {
	// reference of employeeRepository interface for which Spring provides the
	// object through the constructor
	private final EmployeeRepository employeeRepository;

	// Constructor Injection-- for proxy implementation at runtime
	public EmployeeService(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}

	// Add Employee using repository methods (DTO-Entity mapping)
	public EmployeeResponse saveEmployee(EmployeeRequest request) {// takes DTO Object
		// Email validation
		if (employeeRepository.existsByEmail(request.getEmail())) {
			throw new IllegalArgumentException("Email already exists!");
		}
		Employee employee = new Employee();
		employee.setFirstName(request.getFirstName());// copies DTO properties into entity
		employee.setLastName(request.getLastName());
		employee.setEmail(request.getEmail());
		employee.setDepartment(request.getDepartment());
		employee.setSalary(request.getSalary());

		Employee employeeRes = employeeRepository.save(employee);// save employee record in table and return the saved
																	// emp object
		// copy response from DB in DTO
		EmployeeResponse response = new EmployeeResponse();
		response.setId(employeeRes.getId());
		response.setFirstName(employee.getFirstName());
		response.setLastName(employeeRes.getLastName());
		response.setSalary(employeeRes.getSalary());
		response.setEmail(employeeRes.getEmail());
		response.setDepartment(employeeRes.getDepartment());
		return response;

	}

	// Add all employee using repository method
	public List<EmployeeResponse> saveAllEmployee(List<EmployeeRequest> request) {

		List<Employee> employees = new ArrayList<Employee>();
		for (EmployeeRequest e : request) {
			Employee employee = new Employee();
			employee.setFirstName(e.getFirstName());// copies DTO properties into entity
			employee.setLastName(e.getLastName());
			employee.setEmail(e.getEmail());
			employee.setDepartment(e.getDepartment());
			employee.setSalary(e.getSalary());
			employees.add(employee);
		}
		List<Employee> employeeRes = employeeRepository.saveAll(employees);
		// Copy response from DB into DTO
		List<EmployeeResponse> newList = new ArrayList<EmployeeResponse>();
		for (Employee e : employeeRes) {
			EmployeeResponse response = new EmployeeResponse();
			response.setId(e.getId());
			response.setFirstName(e.getFirstName());
			response.setLastName(e.getLastName());
			response.setSalary(e.getSalary());
			response.setEmail(e.getEmail());
			response.setDepartment(e.getDepartment());
			newList.add(response);
		}
		return newList;

	}

	// Get All Employees using repository methods
	public List<EmployeeResponse> getAllEmployees() {
		List<Employee> employeeRes = employeeRepository.findAll(); // retrieves all employee records from table and
																	// returns as list of emp objects
		// DB response copy to DTO
		List<EmployeeResponse> newList = new ArrayList<EmployeeResponse>();
		for (Employee e : employeeRes) {
			EmployeeResponse response = new EmployeeResponse();
			response.setId(e.getId());
			response.setFirstName(e.getFirstName());
			response.setLastName(e.getLastName());
			response.setSalary(e.getSalary());
			response.setEmail(e.getEmail());
			response.setDepartment(e.getDepartment());
			newList.add(response);
		}
		return newList;
	}

	// Get Employee By Id
	public EmployeeResponse getEmployeeById(Long id) {
		Optional<Employee> opt = employeeRepository.findById(id);
		if (opt.isPresent()) {
			Employee employeeRes = opt.get();
			// Copy to DTO
			EmployeeResponse response = new EmployeeResponse();
			response.setId(employeeRes.getId());
			response.setFirstName(employeeRes.getFirstName());
			response.setLastName(employeeRes.getLastName());
			response.setSalary(employeeRes.getSalary());
			response.setEmail(employeeRes.getEmail());
			response.setDepartment(employeeRes.getDepartment());
			return response;
		} else {
			throw new EmployeeNotFoundException("Employee not found with ID :" + id);
		}
	}

	// Update Employee
	public EmployeeResponse updateEmployee(EmployeeRequest request) {
		Employee newemployee = new Employee();
		newemployee.setId(request.getId());
		newemployee.setFirstName(request.getFirstName());// copies DTO properties into entity
		newemployee.setLastName(request.getLastName());
		newemployee.setEmail(request.getEmail());
		newemployee.setDepartment(request.getDepartment());
		newemployee.setSalary(request.getSalary());
		if (newemployee.getId() == null) {
			throw new NullEmployeeIDException("Id must be present to update the fields");
		}
		Optional<Employee> opt = employeeRepository.findById(newemployee.getId());
		if (opt.isPresent()) {
			Employee employeeRes = employeeRepository.save(newemployee); // to update record with new employee
			// Copy to DTO
			EmployeeResponse response = new EmployeeResponse();
			response.setId(employeeRes.getId());
			response.setFirstName(employeeRes.getFirstName());
			response.setLastName(employeeRes.getLastName());
			response.setSalary(employeeRes.getSalary());
			response.setEmail(employeeRes.getEmail());
			response.setDepartment(employeeRes.getDepartment());
			return response;
		} else {
			throw new EmployeeNotFoundException("Employee not found with ID :" + newemployee.getId());
		}
	}

	// Update Employee by Id
	public EmployeeResponse updateEmployeeById(EmployeeRequest request, Long id) {
		// Email validation excluding its own email.
		if (employeeRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
			throw new IllegalArgumentException("Email already exists!");
		}
		Optional<Employee> opt = employeeRepository.findById(id);
		if (opt.isPresent()) {
			Employee existingEmployee = opt.get(); // get existing employee from DB and update fields
			existingEmployee.setFirstName(request.getFirstName());
			existingEmployee.setLastName(request.getLastName());
			existingEmployee.setDepartment(request.getDepartment());
			existingEmployee.setEmail(request.getEmail());
			existingEmployee.setSalary(request.getSalary());
			Employee employeeRes = employeeRepository.save(existingEmployee); // save or persist existing employee
			// Copy to DTO
			EmployeeResponse response = new EmployeeResponse();
			response.setId(employeeRes.getId());
			response.setFirstName(employeeRes.getFirstName());
			response.setLastName(employeeRes.getLastName());
			response.setSalary(employeeRes.getSalary());
			response.setEmail(employeeRes.getEmail());
			response.setDepartment(employeeRes.getDepartment());
			return response;
		} else {
			throw new EmployeeNotFoundException("Employee not found with ID :" + id);
		}
	}

	// Delete Employee by Id
	public void deleteEmployee(Long id) {
		Optional<Employee> opt = employeeRepository.findById(id);
		if (opt.isPresent()) {
			employeeRepository.delete(opt.get());
		} else {
			throw new EmployeeNotFoundException("Employee not found with ID :" + id);

		}
	}

	// Delete All Employees

	public void deleteAllEmployees() {
		List<Employee> list = employeeRepository.findAll();
		if (!list.isEmpty()) {
			employeeRepository.deleteAll();
		} else {
			throw new EmptyEmployeeTableException("Employee table is empty...");
		}
	}

	// Search by first name
	public List<Employee> searchByFirstName(String firstName) {
		Optional<List<Employee>> opt = employeeRepository.findByFirstNameIgnoreCase(firstName);// abstract method
																								// declared in
																								// employeeRepository
																								// interface
		if (opt.isPresent()) {
			return opt.get();

		} else {
			throw new EmployeeNotFoundException("Employee not found");

		}
	}

	// Search by department
	public List<Employee> searchByDepartment(String department) {
		Optional<List<Employee>> opt = employeeRepository.findByDepartmentIgnoreCase(department);// repository
																									// automatically
																									// generates query
																									// to perform the //
																									// operation
		if (opt.isPresent()) {
			return opt.get();

		} else {
			throw new EmployeeNotFoundException("Employee not found");

		}
	}

	// Search by email
	public List<Employee> searchByEmail(String department) {
		Optional<List<Employee>> opt = employeeRepository.findByEmailIgnoreCase(department);
		if (opt.isPresent()) {
			return opt.get();
		} else {
			throw new EmployeeNotFoundException("Employee not found");

		}
	}

	// Pagination and Sorting--

	public Page<Employee> getEmployeewithPagination( // pagination with sorting
			int page, int size, String sortBy, String direction) {
		validateSorting(sortBy, direction);
		// Validate sorting fields before sorting to avoid backend error
		validatePagination(page, size);
		// Validate input fiels to avoid error.
		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(page, size, sort);

		return employeeRepository.findAll(pageable);
	}

	// Sorting
	public List<Employee> getEmployeeWithSorting(String sortBy, String direction) {
		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		return employeeRepository.findAll(sort);// fetched records in sorted format.
	}

	// Employee Statistics calculations
	public EmployeeStatistics getEmployeeStatistics() {

		long totalEmployees = employeeRepository.count();

		long totalDepartments = employeeRepository.countDepartments();

		double averageSalary = employeeRepository.findAverageSalary();

		double highestSalary = employeeRepository.findHighestSalary();

		return new EmployeeStatistics(totalEmployees, totalDepartments, averageSalary, highestSalary);
	}

	// search based on keywords of employee with pagination and sorting
	// repository will search entire employee table records and matched records are
	// returns as page.
	public Page<Employee> searchEmployees(String keyword, int page, int size, String sortBy, String direction) {

		validateSorting(sortBy, direction);
		// Validate sorting fields before sorting to avoid backend error
		validatePagination(page, size);
		// Validate page and size to avoid error.
		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(page, size, sort);

		return employeeRepository.searchEmployees(keyword, pageable);// first search and then sorting and pageable
																		// object
	}

	// Method to validate sorting fields in Pagination, sorting and Searching ,
	// pagination and sorting fields
	private void validateSorting(String sortBy, String direction) {

		List<String> allowedFields = List.of("id", "firstName", "salary", "department");

		if (!allowedFields.contains(sortBy)) {
			throw new IllegalArgumentException("Invalid sorting field: " + sortBy);
		}

		if (!direction.equalsIgnoreCase("asc") && !direction.equalsIgnoreCase("desc")) {
			throw new IllegalArgumentException("Invalid sorting direction. Use asc or desc.");
		}
	}

	// To validate invalid page and page size values if send in Request parameters.
	private void validatePagination(int page, int size) {
		if (page < 0) {
			throw new IllegalArgumentException("Page number cannot be negative.");
		}

		if (size <= 0) {
			throw new IllegalArgumentException("Page size must be greater than zero.");
		}

		if (size > 100) {
			throw new IllegalArgumentException("Page size cannot exceed 100.");
		}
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
