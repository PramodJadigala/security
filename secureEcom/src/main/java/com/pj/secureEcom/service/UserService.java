package com.pj.secureEcom.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.pj.secureEcom.model.Users;
import com.pj.secureEcom.repo.UserRepo;

@Service
public class UserService {
	private static final Logger log = LoggerFactory.getLogger(UserService.class);
	@Autowired
	private UserRepo repo;
	
	@Autowired
	AuthenticationManager authManager;
	
	@Autowired
	private JWTService jwtService;
	
	private BCryptPasswordEncoder encoder= new BCryptPasswordEncoder(12);
	
	public Users register(Users user) {
		user.setPassword(encoder.encode(user.getPassword()));
		return repo.save(user);
	}

	public String verify(Users user) {
	    System.out.println("=== VERIFY METHOD CALLED ===");
	    System.out.println("Username: " + user.getUsername());
	    System.out.println("Password: " + user.getPassword());

	    try {
	        Authentication authentication = authManager.authenticate(
	            new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
	        );
	        
	        System.out.println("Authentication Success: " + authentication.isAuthenticated());
	        
	        if (authentication.isAuthenticated()) {
	            String token = jwtService.generateToken(user.getUsername());
	            System.out.println("JWT Generated Successfully");
	            return token;
	        }
	    } catch (Exception e) {
	        System.out.println("Authentication Failed: " + e.getMessage());
	        e.printStackTrace();
	    }
	    
	    return "fail";
	}
//	public String verify(Users user) {
//	   System.out.println("verifying");
//		Authentication authentication =
//				authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
//		if(authentication.isAuthenticated()) {
//			return jwtService.generateToken(user.getUsername());
//			
//		}
//		return "fail";
//	}

	public List<Users> getAllUsers() {
		log.info("in getAllUsers method ");
		return repo.findAll();
	}

}
