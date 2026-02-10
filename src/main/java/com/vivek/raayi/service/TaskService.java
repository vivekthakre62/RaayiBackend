package com.vivek.raayi.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vivek.raayi.entity.Task;
import com.vivek.raayi.repository.TaskRepo;

@Service
public class TaskService {

	@Autowired
	private TaskRepo taskRepo;
	
    public TaskService(TaskRepo taskRepo) {
    	this.taskRepo = taskRepo;
    }
     
    public String addTask(Task task) {

        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }

        if (task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }

        // ✅ Fix for your error
        if (task.getPriority() == null || task.getPriority().isBlank()) {
            task.setPriority("MEDIUM");
        }

        if (task.getStatus() == null || task.getStatus().isBlank()) {
            task.setStatus("TODO");
        }

        // optional fields safety
        if (task.getTaskDesc() == null) {
            task.setTaskDesc("");
        }

        if (task.getAssigni() == null) {
            task.setAssigni("UNASSIGNED");
        }

        taskRepo.save(task);

        return "Task added successfully";
    }

   
    public List<Task> getTask() {
        List<Task> taskList = taskRepo.findAll();
        return taskList.isEmpty() ? List.of() : taskList;
    }
    public List<Task> getTaskByUserName(String assigni){
    	List<Task> taskList = taskRepo.findTaskByAssigni(assigni);
    	return taskList;
    }
    public int totalTask() {
    	 List<Task> taskList = taskRepo.findAll();
    	 return taskList.size();
    }
    public String updateTaskStatus(long taskId,String status) {
    	@SuppressWarnings("deprecation")
		Task task = taskRepo.getById(taskId);
          task.setStatus(status);
          taskRepo.save(task);
    	return "Task status updated";
    }

}
