package com.vivek.raayi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vivek.raayi.Dto.TeamCreateRequest;
import com.vivek.raayi.Dto.TeamResponseDto;
import com.vivek.raayi.entity.TeamCreation;
import com.vivek.raayi.entity.User;
import java.util.stream.Collectors;
import com.vivek.raayi.repository.TeamCreationRepo;
import com.vivek.raayi.repository.UserRepo;

@Service
public class TeamCreationService {

    private final TeamCreationRepo teamRepo;
    private final UserRepo userRepo;

    public TeamCreationService(TeamCreationRepo teamRepo, UserRepo userRepo) {
        this.teamRepo = teamRepo;
        this.userRepo = userRepo;
    }

    public TeamCreation createTeam(TeamCreateRequest request) {

        User pm = userRepo.findById(request.getProjectManagerId())
                .orElseThrow(() -> new RuntimeException("Project Manager not found"));

        List<User> assignies = userRepo.findAllById(request.getAssigniIds());

        if (assignies.isEmpty()) {
            throw new RuntimeException("No assignies selected");
        }

        TeamCreation team = new TeamCreation();
        team.setTeamName(request.getTeamName());
        team.setProjectManager(pm);

        // ✅ SAVE FIRST → ID GENERATED
        TeamCreation savedTeam = teamRepo.save(team);

        // ✅ THEN SET MANY-TO-MANY
        savedTeam.setAssignies(assignies);

        return teamRepo.save(savedTeam);
    }

    
    public List<TeamResponseDto> getTeams() {

        List<TeamCreation> teams = teamRepo.findAll();

        return teams.stream()
                .map(team -> {
                    TeamResponseDto dto = new TeamResponseDto();

                    dto.setId(team.getId());
                    dto.setTeamName(team.getTeamName());

                    if (team.getProjectManager() != null) {
                        dto.setProjectManagerId(
                                team.getProjectManager().getId()
                        );
                        dto.setProjectManagerName(
                                team.getProjectManager().getName()
                        );
                    }

                    if (team.getAssignies() != null) {
                        dto.setAssigniIds(
                                team.getAssignies()
                                        .stream()
                                        .map(User::getId)
                                        .collect(Collectors.toList())
                        );

                        dto.setAssigniNames(
                                team.getAssignies()
                                        .stream()
                                        .map(User::getName)
                                        .collect(Collectors.toList())
                        );
                    }

                    return dto;
                })
                .collect(Collectors.toList());
    }

}
