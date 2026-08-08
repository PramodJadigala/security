package com.pj.secureEcom.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.pj.secureEcom.model.UserPrincipal;
import com.pj.secureEcom.model.Users;
import com.pj.secureEcom.repo.UserRepo;

@Service
public class MyUserDetailsService implements UserDetailsService  {
	
	@Autowired
	private UserRepo repo;

//	@Override
//	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//	    Users user=  repo.findByUsername(username);
//	    if(user == null) {
//	    	System.out.println("user not found");
//	    	throw new UsernameNotFoundException("user not found ");
//	    }
//		return new UserPrincipal(user);
//	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	    System.out.println("=== loadUserByUsername called with: '" + username + "' ===");
	    
	    Users user = repo.findByUsername(username);
	    
	    System.out.println("User from DB: " + user);
	    
	    if (user == null) {
	        System.out.println("❌ USER NOT FOUND in database: " + username);
	        throw new UsernameNotFoundException("user not found: " + username);
	    }
	    
	    System.out.println("✅ USER FOUND: " + user.getUsername());
	    return new UserPrincipal(user);
	}
		
}
