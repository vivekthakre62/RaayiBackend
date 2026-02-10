package com.vivek.raayi.Dto;

import java.util.List;

public class TeamCreateRequest {

    private String teamName;
    private Long projectManagerId;
    private List<Long> assigniIds;

    public TeamCreateRequest() {}

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public Long getProjectManagerId() {
        return projectManagerId;
    }

    public void setProjectManagerId(Long projectManagerId) {
        this.projectManagerId = projectManagerId;
    }

    public List<Long> getAssigniIds() {
        return assigniIds;
    }

    public void setAssigniIds(List<Long> assigniIds) {
        this.assigniIds = assigniIds;
    }
}
