package m.jsp.Employee.Management.System.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity  // marks as jpa entity
@Table(name="users")  // table name -- users
public class User {
	@Id  // primary key
	@GeneratedValue(strategy=GenerationType.IDENTITY)  // auto generate id
	 private Long id;
	@Column(unique=true, nullable=false) // prevent duplicate username
	 private String username;
	@Column(nullable= false)        // column cannot be null.
	 private String password;
	@Column(nullable=false)
	 private String role;
	 public User() {
		super();
	 }
	 public Long getId() {
		 return id;
	 }
	 public void setId(Long id) {
		 this.id = id;
	 }
	 public String getUsername() {
		 return username;
	 }
	 public void setUsername(String username) {
		 this.username = username;
	 }
	 public String getPassword() {
		 return password;
	 }
	 public void setPassword(String password) {
		 this.password = password;
	 }
	 public String getRole() {
		 return role;
	 }
	 public void setRole(String role) {
		 this.role = role;
	 }
	 

}
