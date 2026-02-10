package com.vivek.raayi.Dto;

import java.util.List;

public class TeamResponseDto {


    private Long id;
    private String teamName;
    private Long projectManagerId;
    private String projectManagerName;
    private List<Long> assigniIds;
    private List<String> assigniNames;

    public TeamResponseDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }

    public Long getProjectManagerId() { return projectManagerId; }
    public void setProjectManagerId(Long projectManagerId) {
        this.projectManagerId = projectManagerId;
    }

    public String getProjectManagerName() { return projectManagerName; }
    public void setProjectManagerName(String projectManagerName) {
        this.projectManagerName = projectManagerName;
    }

    public List<Long> getAssigniIds() { return assigniIds; }
    public void setAssigniIds(List<Long> assigniIds) {
        this.assigniIds = assigniIds;
    }

    public List<String> getAssigniNames() { return assigniNames; }
    public void setAssigniNames(List<String> assigniNames) {
        this.assigniNames = assigniNames;
    
    }


}
