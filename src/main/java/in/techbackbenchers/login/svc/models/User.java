/**
 * 
 */
package in.techbackbenchers.login.svc.models;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import in.techbackbenchers.login.svc.enums.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 */
@Data
@Entity
@Table(name = "TBL_USER")
public class User implements UserDetails {

	/**
	 * 
	 */
	private static final long serialVersionUID = -574906197807600967L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Getter
	@Setter
	@Column(name = "USERNAME")
	private String username;

	@Getter
	@Setter
	@Column(name = "PASSWORD")
	private String password;

	@Getter
	@Setter
	@Column(name = "FULL_NAME")
	private String fullName;

	@Getter
	@Setter
	@Enumerated(EnumType.STRING)
	@Column(name = "ROLE")
	private Role role;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		String role = this.role.name();
		String prefixedRole = role.startsWith("ROLE_") ? role : "ROLE_" + role;
		return List.of(new SimpleGrantedAuthority(prefixedRole));
	}

	@Override
	public String getPassword() {
		return this.password;
	}

	@Override
	public String getUsername() {
		return this.username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public Role getRole() {
		return role;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

}
