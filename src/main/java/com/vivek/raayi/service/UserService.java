package com.vivek.raayi.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.vivek.raayi.Dto.LoginResponse;
import com.vivek.raayi.entity.User;
import com.vivek.raayi.repository.UserRepo;
import com.vivek.raayi.util.JwtUtil;


@Service
public class UserService {

	 private final UserRepo userRepo;
	    private final PasswordEncoder passwordEncoder;
	    private final JwtUtil jwtUtil;

	    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
	        this.userRepo = userRepo;
	        this.passwordEncoder = passwordEncoder;
	        this.jwtUtil = jwtUtil;
	    }

	    public LoginResponse loginUser(String email, String password, String role) {
	        User user = userRepo.findByEmail(email)
	                .orElseThrow(() -> new RuntimeException("User not found"));
	        

	        if (!passwordEncoder.matches(password, user.getPassword())) {
	        	throw new RuntimeException("Password not match!");
	        }

	        if (role != null && !role.equalsIgnoreCase(user.getRole())) {
	        	throw new RuntimeException("Role dees not match!");
	        }

	        String token = jwtUtil.generateToken(user.getEmail());

	        return new LoginResponse("Login successful!", user, token);
	    }
	    public List<User> getAllUsers(){
	    	List<User> users = userRepo.findAll();
	    	List<User> developer = new ArrayList<>();
	    	for(User user:users) {
	    		if(user.getRole().equalsIgnoreCase("developer")) {
	    			developer.add(user);
	    		}
	    	}
	    	return developer;
	    }
	    public List<User> getAllManager(){
	    	List<User> users = userRepo.findAll();
	    	List<User> manager = new ArrayList<>();
	    	for(User user:users) {
	    		if(user.getRole().equalsIgnoreCase("PROJECT_MANAGER")) {
	    			manager.add(user);
	    		}
	    	}
	    	return manager;
	    }
}
