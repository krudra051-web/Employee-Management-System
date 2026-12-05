package m.jsp.Employee.Management.System.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import m.jsp.Employee.Management.System.Entity.Employee;

// Employee is entity class on which database operations are performed
// Long is data type of primary key (id)
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	Optional<List<Employee>> findByFirstNameIgnoreCase(String firstName);// search emp by first name

	Optional<List<Employee>> findByDepartmentIgnoreCase(String department); // search emp by department

	Optional<List<Employee>> findByEmailIgnoreCase(String email);// search by email

	long count(); // Total employees

	@Query("SELECT COUNT(DISTINCT e.department) FROM Employee e") // to write dataBase query
	long countDepartments();

	@Query("SELECT AVG(e.salary) FROM Employee e")
	double findAverageSalary();

	@Query("SELECT MAX(e.salary) FROM Employee e")
	double findHighestSalary();

	// Query parameter-to search based on employee parameters , and pageable is to
	// serach with pagination.
	@Query("""
			    SELECT e FROM Employee e
			    WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :keyword, '%'))
			       OR LOWER(e.lastName) LIKE LOWER(CONCAT('%', :keyword, '%'))
			       OR LOWER(e.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
			       OR LOWER(e.department) LIKE LOWER(CONCAT('%', :keyword, '%'))
			""")
	Page<Employee> searchEmployees(@Param("keyword") String keyword, Pageable pageable);

	boolean existsByEmail(String email);

	boolean existsByEmailAndIdNot(String email, Long id);

}

// Repository layer-- is reponsible for communication with database to perform database operations
// Jpa Repository is interface provided by spring data jpa.
// Jpa Repository provides predefined methods for CRUD operations.(reduce boiler plate code)
// we do not to write SQL queries manually and manage connections (JDBC)
// Handles persistence (database related operations)

// save()-- to insert or update record
// findById() -- to find employee by Id
// findAll() -- retrieve all employees
// deleteById-- Delete employee by Id
// exists By Id-- Checks whether employee exists or not

// There is no implementation class exists for Jpa repository. Spring automatically
// creates a proxy implementation at runtime.

// Methods declared in repository class for which
//Spring Data Jpa reads method name and automatically generates database query. These are called
// derived methods. suchas -- findByDepartmentIgnoreCase