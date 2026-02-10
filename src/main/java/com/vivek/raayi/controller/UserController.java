package com.vivek.raayi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.vivek.raayi.Dto.LoginResponse;
import com.vivek.raayi.entity.User;
import com.vivek.raayi.repository.UserRepo;
import com.vivek.raayi.service.UserService;
import com.vivek.raayi.util.JwtUtil;

@RestController 
@CrossOrigin(origins = "http://localhost:3000") 
@RequestMapping("/api/raayi")
public class UserController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired 
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<LoginResponse> register(@RequestBody User user) {

        if (user.getPassword() == null || user.getPassword().isBlank()) {
            return ResponseEntity.badRequest()
                .body(new LoginResponse("Password cannot be empty", null, null));
        }

        // 👉 ENCODE PASSWORD
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 👉 DEFAULT ROLE IF NULL
        if (user.getRole() == null) {
            user.setRole("USER");
        }

        User savedUser = userRepo.save(user);

        String token = jwtUtil.generateToken(savedUser.getEmail());

        return ResponseEntity.ok(
            new LoginResponse("Registration successful", savedUser, token)
        );
    }
    
   @PostMapping("/login")
   public ResponseEntity<LoginResponse> login(@RequestBody User user){
	         String email = user.getEmail();
	         String password = user.getPassword();
	         String role = user.getRole();
	         LoginResponse loginResponse = userService.loginUser(email, password, role);
	         return ResponseEntity.ok(loginResponse);
   }
   
   @GetMapping("/getDev")
   public ResponseEntity<List<User>> getDev(){
	   return ResponseEntity.ok(userService.getAllUsers());
   }
   
   @GetMapping("/getManager")
   public ResponseEntity<List<User>> getManager(){
	   return ResponseEntity.ok(userService.getAllManager());
   }
}
