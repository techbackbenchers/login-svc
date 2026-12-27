package in.techbackbenchers.login.svc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "in.techbackbenchers.login.svc")
public class LoginSvcApplication {

	public static void main(String[] args) {
		ApplicationContext ctx = SpringApplication.run(LoginSvcApplication.class, args);
		System.out.println(String.format(">>>>> %s is started successfully", ctx.getId()));
	}

}
