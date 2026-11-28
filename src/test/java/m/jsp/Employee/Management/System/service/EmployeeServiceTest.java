package m.jsp.Employee.Management.System.service;


import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.Mockito.*;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import m.jsp.Employee.Management.System.Entity.Employee;
import m.jsp.Employee.Management.System.repository.EmployeeRepository;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @Mock
	private EmployeeRepository employeeRepository;
    @InjectMocks
	private EmployeeService employeeService;  
    
    @Test
    void testGetEmployeeById() {
    	Employee employee = new Employee();
    	employee.setId(12L);
    	employee.setFirstName("Aman");
   
    	when(employeeRepository.findById(12L)).thenReturn(Optional.of(employee));
    	
    	Employee result = employeeService.getEmployeeById(12L);
    	
    	assertNotNull(result);
    	assertEquals("Aman", result.getFirstName());
  
    	verify(employeeRepository).findById(12L);
    	
    
    	
    	
    	
    }
	
}
