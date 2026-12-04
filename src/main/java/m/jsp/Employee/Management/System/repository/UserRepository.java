package m.jsp.Employee.Management.System.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import m.jsp.Employee.Management.System.Entity.User; // Entity class
// to communciate with users table in database
public interface UserRepository extends JpaRepository<User,Long>{ // <Entityclasstype , primary key data type>
                   
	    Optional<User> findByUsername(String username);// each username gives one user. (unique)
	     boolean existsByUsername(String username);
}



// Optional in spring data jpa-> Optional acts like a container in which value which may be present or not present.
// It helps to handle situations when record is not present in the database without directly returning null.
// It helps to boiler plate code for null checks.
// It prevents null pointer exception.
// In this case, we can throw exception like "record not found".
