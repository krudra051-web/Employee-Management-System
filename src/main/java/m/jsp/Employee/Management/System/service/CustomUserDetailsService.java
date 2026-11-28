package m.jsp.Employee.Management.System.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;//predefined  interface
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import m.jsp.Employee.Management.System.Entity.User;
import m.jsp.Employee.Management.System.repository.UserRepository;
// Spring security uses this service to get user details from DB and then use Password Encoder to verify user with credentials stored in DB,
@Service
public class CustomUserDetailsService implements UserDetailsService{
        private final UserRepository userRepository;
         // Constructor Injection
		public CustomUserDetailsService(UserRepository userRepository) {
			super();
			this.userRepository = userRepository;
		}
		 @Override
		 public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		 
			 User user = userRepository.findByUsername(username).orElseThrow(()->{
				throw  new UsernameNotFoundException("User Not found");
			 });
			 
			 return org.springframework.security.core.userdetails.User.withUsername(user.getUsername()).password(user.getPassword()).roles(user.getRole()).build();
		 }
      
}
// The method loadUserByUserName(String username)-- is called by spring when a user tries to authenticate (when user enters username and password)
// and then returns userDetails from database to spring security, if user exists in database.
// i.e returns username , password(encoded) and role to spring security as spring security authority.
// User details are registered with spring security.
// Now spring security use password encoder to match the password which is entered by user and encoded password stored in database
//(to verify the password) , if they are same then spring security allow user to enter into application otherwise user
// will get HTTP 401 unauthorized as response.

// The purpose-- to verify users using credentials stored in DB.