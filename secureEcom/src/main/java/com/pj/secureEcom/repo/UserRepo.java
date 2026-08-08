package com.pj.secureEcom.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.pj.secureEcom.model.Users;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer> {
	
	Users findByUsername(String username);

}
