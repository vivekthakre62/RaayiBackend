package com.vivek.raayi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vivek.raayi.entity.TeamCreation;

@Repository
public interface TeamCreationRepo extends JpaRepository<TeamCreation, Long> {
    
}
