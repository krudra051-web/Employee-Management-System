package m.jsp.Employee.Management.System.dto;
// DTO-- It is used to transfer data between layers of application. This helps to seperate database entities from
// from API request and response objects.(not expose entities in request and response)

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


// DTO Layer
public class EmployeeRequest {
	
	private Long id;
	@NotBlank(message= "First name is required")
       private String firstName;
	@NotBlank(message= "Last name is required")
       private String lastName;
	@NotBlank(message= "Email is required")
	@Email(message= "Enter a valid email address")
       private String email;
	@NotBlank(message="Department is required")
       private String department;
	@NotNull( message= "Salary is required")
	@DecimalMin(value="0.0", message="Salary cannot be negative")
       private BigDecimal salary;
       public EmployeeRequest() {
    	   
       }
	   public String getFirstName() {
		   return firstName;
	   }
	   public void setFirstName(String firstName) {
		   this.firstName = firstName;
	   }
	   public String getLastName() {
		   return lastName;
	   }
	   public void setLastName(String lastName) {
		   this.lastName = lastName;
	   }
	   public String getEmail() {
		   return email;
	   }
	   public void setEmail(String email) {
		   this.email = email;
	   }
	   public String getDepartment() {
		   return department;
	   }
	   public void setDepartment(String department) {
		   this.department = department;
	   }
	   public BigDecimal getSalary() {
		   return salary;
	   }
	   public void setSalary(BigDecimal salary) {
		   this.salary = salary;
	   }
	   public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
       
}

// Annotations are provided by Bean validation to provide validation rules.
// @NotBlank-- rejects null , empty strings
// @Not Null - rejects null values
// @DecimalMin-- checks minimum numerical value
// @Email-- checks email format
// If user voilates this constaints , then he gets message.