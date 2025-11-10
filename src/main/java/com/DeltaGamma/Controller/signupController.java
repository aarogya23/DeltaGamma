package com.DeltaGamma.Controller;

import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.DeltaGamma.Model.UserClass;
import com.DeltaGamma.Repository.UserRepository;

@Controller
public class signupController {
	
	@Autowired
	private JavaMailSender mailSender;
	
	@Autowired
	private UserRepository urepo;
	
	
	@GetMapping("/signup")
	
	public String signUppage() {
		
		return "registration";
	}
	
	@PostMapping("/signup")
	public String sigupPagePost (@ModelAttribute UserClass ur) {
		
		String username=ur.getUsername();
		String password=ur.getPassword();
		String email = ur.getEmail();	
		
		urepo.save(ur);
		
		//Sending email mto the user based on their email address
		
		SimpleMailMessage message = new SimpleMailMessage();
		
		message.setTo(email);
		message.setSubject("Account Creation");
		message.setText("Congratulation !!! You have done it bro");
		
		
		   // Send email
	    try {
	        mailSender.send(message);
	        System.out.println("Email sent successfully to " + email);
	    } catch (Exception e) {
	        System.err.println("Error sending email: " + e.getMessage());
	    }
		
		
		return "front";
	}

}
