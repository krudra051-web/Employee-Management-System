//package m.jsp.Employee.Management.System.service;
//
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//import static org.mockito.Mockito.*;
//
//import java.util.Optional;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import m.jsp.Employee.Management.System.Entity.Employee;
//import m.jsp.Employee.Management.System.repository.EmployeeRepository;
// JUnit5 Test class

//
//
// This annotation integrates mokito extension with JUnit5 test class
//@ExtendWith(MockitoExtension.class)
//public class EmployeeServiceTest {
//    @Mock // create  a mock repository
//	private EmployeeRepository employeeRepository;
//    @InjectMocks // injects the mock into employeeService
//	private EmployeeService employeeService;  
//    
//    @Test // to indicate a test method
//    void testGetEmployeeById() {
//    	Employee employee = new Employee();
//    	employee.setId(12L);
//    	employee.setFirstName("Aman");
//   // when repository searches for employee based on id then return our object(employee)
//    	when(employeeRepository.findById(12L)).thenReturn(Optional.of(employee));
//    	//actual result if service calls this method.
//    	Employee result = employeeService.getEmployeeById(12L);
//    	
//    	
//    	// verfiy the result
//    	assertNotNull(result); // assertion to check result exist
//    	assertEquals("Aman", result.getFirstName());  // to check result first name is "Aman";
//  
//    	verify(employeeRepository).findById(12L);
//    	
//    
//    	
//    	
//    	
//    }
//	
//}
