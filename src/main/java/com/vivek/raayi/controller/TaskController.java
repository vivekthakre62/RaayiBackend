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

import com.vivek.raayi.Dto.TaskStatusUpdateRequest;
import com.vivek.raayi.entity.Task;
import com.vivek.raayi.service.TaskService;

@Controller
@RequestMapping("/api/raayi")
@CrossOrigin(origins = "http://localhost/3000")
public class TaskController {

	@Autowired
	private TaskService taskService;
	
	@PostMapping("/taskAdd")
	public ResponseEntity<String> addNewTask(@RequestBody Task task){
		return ResponseEntity.ok(taskService.addTask(task));
	}
	
	@GetMapping("/getTask")
	public ResponseEntity<List<Task>> getAllTasks(){
		return ResponseEntity.ok(taskService.getTask());
	}
	@GetMapping("/totalTask")
	public ResponseEntity<Integer> totalTask(){
		return ResponseEntity.ok(taskService.totalTask());
	}
	@PostMapping("/updateStatus")
	public ResponseEntity<String> updateStatus(
	        @RequestBody TaskStatusUpdateRequest request) {

	    return ResponseEntity.ok(
	        taskService.updateTaskStatus(
	            request.getTaskId(),
	            request.getStatus()
	        )
	    );
	}

}
