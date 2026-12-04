package m.jsp.Employee.Management.System.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import m.jsp.Employee.Management.System.Entity.Employee;
// Employee is entity class on which database operations are performed
// Long is data type of primary key (id)
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
         
	Optional<List<Employee>> findByFirstNameIgnoreCase(String firstName);// search emp by first name
	Optional<List<Employee>> findByDepartmentIgnoreCase(String department); // search emp by department
	Optional<List<Employee>> findByEmailIgnoreCase(String email);// search by email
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