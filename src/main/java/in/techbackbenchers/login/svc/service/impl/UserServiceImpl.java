/**
 * 
 */
package in.techbackbenchers.login.svc.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import in.techbackbenchers.login.svc.enums.Role;
import in.techbackbenchers.login.svc.models.User;
import in.techbackbenchers.login.svc.repos.UserRepository;
import in.techbackbenchers.login.svc.service.UserService;

/**
 * 
 */
@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));
	}

	public User createUser(User user) {
		
		String username = user.getUsername();
		
		User existingUser =userRepository.findByUsername(username).orElse(null);
		if(existingUser!=null)
		{
			return null;
		}
		else
		{
			String password = user.getPassword();
			user.setPassword(new BCryptPasswordEncoder().encode(password));
			user.setRole(Role.USER);

			user = userRepository.save(user);

			return user;
		}
	}
}
