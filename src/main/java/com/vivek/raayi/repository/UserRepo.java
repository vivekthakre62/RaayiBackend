package com.vivek.raayi.repository; 

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vivek.raayi.entity.User;



public interface UserRepo extends JpaRepository<User, Long> {
	Optional<User>  findByEmail(String emailId);
    Optional<User> findById(Long id);
    
    List<User> findByRole(String role);
    
   

}
