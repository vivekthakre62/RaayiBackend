package com.vivek.raayi.Dto;

public class TaskStatusUpdateRequest {

    private long taskId;
    private String status;

    public TaskStatusUpdateRequest() {}

    public long getTaskId() {
        return taskId;
    }

    public void setTaskId(long taskId) {
        this.taskId = taskId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
