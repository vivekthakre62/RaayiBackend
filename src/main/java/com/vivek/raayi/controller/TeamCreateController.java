package com.vivek.raayi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import com.vivek.raayi.Dto.TeamCreateRequest;
import com.vivek.raayi.Dto.TeamResponseDto;
import com.vivek.raayi.entity.TeamCreation;
import com.vivek.raayi.service.TeamCreationService;

@Controller
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/raayi")
public class TeamCreateController {

	@Autowired
	private TeamCreationService teamService;
	
    public TeamCreateController(TeamCreationService teamService) {
    	this.teamService = teamService;

    }
    @PostMapping("/addTeam")
    public ResponseEntity<TeamCreation> addTeam(@RequestBody TeamCreateRequest teamCreateRequest){
    	TeamCreation teamCreation = teamService.createTeam(teamCreateRequest);
    	return ResponseEntity.ok(teamCreation);
    }
    @GetMapping("/getTeam")
    public ResponseEntity<List<TeamResponseDto>> getAllTeams() {
        List<TeamResponseDto> teams = teamService.getTeams();
        return ResponseEntity.ok(teams);
    }
}
