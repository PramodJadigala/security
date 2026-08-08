package com.pj.secureEcom.controller;

import java.util.List;
import java.util.logging.LogManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.pj.secureEcom.model.Users;
import com.pj.secureEcom.service.UserService;

@RestController
public class UserController {
	
//	private static final Logger log = LogManager.getLogger(UserController.class);
	
	private static final Logger log = LoggerFactory.getLogger(UserController.class);
	@Autowired
	private UserService userService;
	
	@GetMapping("/users")
	public List<Users> getAllUsers() {
		log.info("in users api");
	    return userService.getAllUsers();   
	}	
	@PostMapping("/register")
	public Users register(@RequestBody Users user) {
		
		return userService.register(user);
		
	}
	@PostMapping("/signin")
	public String login(@RequestBody Users user) {
		
		return userService.verify(user);
		
	}
//	@PostMapping("/login")
//	public String login(@RequestBody Users user) {
//	    System.out.println("=== LOGIN CONTROLLER CALLED ===");
//	    System.out.println("Raw User Object: " + user);
//	    System.out.println("Username received: '" + user.getUsername() + "'");
//	    System.out.println("Password received: '" + user.getPassword() + "'");
//	    
//	    return "Success";
	}

