package m.jsp.Employee.Management.System.Exception;
// Custom Exception -- Unchecked Exception
public class EmployeeNotFoundException extends RuntimeException {

	public EmployeeNotFoundException(String message) {
		super(message);  // passes message to parent Exception
	}
      
}
