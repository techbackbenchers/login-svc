package in.techbackbenchers.login.svc.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import in.techbackbenchers.login.svc.models.User;

@Controller
public class DashboardController {
	
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
    Authentication authentication = 
                SecurityContextHolder.getContext().getAuthentication();
     User user = (User) authentication.getPrincipal();
     model.addAttribute("user",user);
        return "dashboard";
    }
}
