/**
 * 
 */
package in.techbackbenchers.login.svc.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import in.techbackbenchers.login.svc.models.User;

/**
 * 
 */
public interface UserService extends UserDetailsService {

	public User createUser(User user);
}
