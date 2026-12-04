package m.jsp.Employee.Management.System.Entity;

//Entity class--java class which represents table in database.
//fields of class represent columns of table.
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "employee")
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "first_name", nullable = false)
	private String firstName;
	@Column(name = "lastname", nullable = false)
	private String lastName;
	@Column(unique = true, nullable = false)
	private String email;
	private String department;
	private BigDecimal salary;

	// Default Constructor
	public Employee() {

	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

}

//Annotations used to create Entity class
//class- level annotaions
//@Entity-- marks the class as JPA Entity. Hibernate maps the class as table in database
//@Table-- to specify the table name

//field-level annotations
//@Id-- is used to marks the field as primary key of table
//@GeneratedValue-- for automatic generation of primary key values
//strategy attribute is used to specify generation type, Identity-- uses database generated identity value.
//We can set it to auto or sequence

//@Column-- to specify column name and constraints .It accepts name , nullable , unique attributes

//Bigdecimal for salary is used to provide more precise salary calculations than double.