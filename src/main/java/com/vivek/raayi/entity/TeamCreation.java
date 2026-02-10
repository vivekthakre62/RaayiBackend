package com.vivek.raayi.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "teams")
public class TeamCreation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
      
    private String teamName;
    
    @ManyToOne
    @JoinColumn(name = "project_manager_id", nullable = false)
    private User projectManager;

    @ManyToMany
    @JoinTable(
        name = "teams_assignies",
        joinColumns = @JoinColumn(name = "team_creation_id"),
        inverseJoinColumns = @JoinColumn(name = "assignies_id")
    )
    private List<User> assignies;

    
    public TeamCreation() {
    }

    // 🔹 All-args constructor
    public TeamCreation(Long id, User projectManager, List<User> assignies,String teamName) {
        this.id = id;
        this.projectManager = projectManager;
        this.assignies = assignies;
        this.teamName = teamName;
    }

    // 🔹 Getters & Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getProjectManager() {
        return projectManager;
    }

    public void setProjectManager(User projectManager) {
        this.projectManager = projectManager;
    }

    public List<User> getAssignies() {
        return assignies;
    }

    public void setAssignies(List<User> assignies) {
        this.assignies = assignies;
    }
    public void setTeamName(String teamName) {
    	this.teamName = teamName;
    }
    
    public String getTeamName() {
    	return teamName;
    }
}
