package in.techbackbenchers.login.svc.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import in.techbackbenchers.login.svc.service.UserService;

@Configuration
@EnableWebSecurity
public class WebSecurity {

	@Autowired
    private UserService userService;
	
    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {

		http.csrf(httpSecurityCsrfConfigurer -> httpSecurityCsrfConfigurer.disable())
		.authorizeHttpRequests(
				auth -> auth.requestMatchers("/login", "/register", "/forgot-password", "/css/**", "/images/**")
						.permitAll().anyRequest().authenticated())
				.formLogin(form -> form.loginPage("/login").loginProcessingUrl("/login")
						.defaultSuccessUrl("/dashboard", true).failureUrl("/login?error=true").permitAll())
				.logout(logout -> logout.logoutSuccessUrl("/login?logout=true"));

		return http.build();
	}
	
	@Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


}
