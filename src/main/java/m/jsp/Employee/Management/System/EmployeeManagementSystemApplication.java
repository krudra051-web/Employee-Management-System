package m.jsp.Employee.Management.System; // package in which main application class is present

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 3 annotations-- 
// @Configuration-- marks the class as configuration class for IOC.  
// @Component scan-- It used to configure the package in which spring managed components are present.
// @Enable Auto Configuration-- It is used to enable configurations of Spring MVC (Dispatcher servlet and Intialization of Apache Tomcat server)

@SpringBootApplication // main application class
public class EmployeeManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementSystemApplication.class, args);// to start the spring application
																				// context, enabling
																				// auto-configurations, configure the
																				// package for bean creation, starts the
																				// embedded server
	}

}

// @Spring boot application scan the package in which main application class is present and its subpackages