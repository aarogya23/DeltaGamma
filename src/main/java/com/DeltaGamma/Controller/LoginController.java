package com.DeltaGamma.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;  // CORRECT IMPORT - Spring's Model
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.DeltaGamma.Model.ImageClass;
import com.DeltaGamma.Model.UserClass;
import com.DeltaGamma.Repository.ImageRepository;
import com.DeltaGamma.Repository.UserRepository;

@Controller
public class LoginController {

    @Autowired
    private UserRepository urepo;  // Make sure variable name is consistent
    
    @Autowired
    private ImageRepository imgrepo;
    


    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/loginbro")
    public String loginPostmethod(@ModelAttribute UserClass uc, Model model) {
    	
    	// Fetch all images from database
        List<ImageClass> images = imgrepo.findAll();
        
        // Add images to model so they can be accessed in the template
        model.addAttribute("images", images);

        String username = uc.getUsername();
        String password = uc.getPassword();

      

        // Then check regular user credentials
        boolean result = urepo.existsByUsernameAndPassword(username, password);

        if(result == true) {
            model.addAttribute("username", username);
            return "Dashboard";
        }
        // Check for admin credentials first
        else if("Admin".equals(username) && "abc".equals(password)) {
        	List<UserClass> users = urepo.findAll();
            model.addAttribute("uList", users);
            return "admin";
        }
        else {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
    }
}