package in.techbackbenchers.login.svc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.techbackbenchers.login.svc.models.User;
import in.techbackbenchers.login.svc.service.UserService;

@Controller
public class LoginController {
	
	@Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @GetMapping("/register")
    public String register(Model model) {
    	User user = new User();
        model.addAttribute("user",user);
        return "register";
    }

    @PostMapping("/register")
    public String create(@ModelAttribute("user") User user,Model model){
    	User u = userService.createUser(user);
        if(u==null)
        {
        	model.addAttribute("error", "User Already Exists!");
        }
        else
        {
        	model.addAttribute("success", "User has been created successfully. Please login!");
        }
    	return "login";
    }
}
