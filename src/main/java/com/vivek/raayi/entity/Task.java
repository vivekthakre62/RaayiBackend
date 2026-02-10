package com.vivek.raayi.entity;

import jakarta.persistence.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "task")
public class Task {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    
	    @Column(nullable = false)
	    private String title;

	    @Column(length = 1000)
	    private String taskDesc;


	    @Column(nullable = false)
	    private String status;

	 
	    @Column(nullable = false)
	    private String priority;


	    private String assigni;

	    @SuppressWarnings("deprecation")
		@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	    @Temporal(TemporalType.DATE)
	    private Date dueDate;

	    private String tags;

	    public Task() {}
	    
	    // getters & setters (same as yours)


    public Task(Long id, String title, String taskDesc, String status, String priority,
                String assigni, Date dueDate, String tags) {
        this.id = id;
        this.title = title;
        this.taskDesc = taskDesc;
        this.status = status;
        this.priority = priority;
        this.assigni = assigni;

        this.dueDate = dueDate;
        this.tags = tags;
    }

    /* ---------- Getters & Setters ---------- */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTaskDesc() {
        return taskDesc;
    }

    public void setTaskDesc(String taskDesc) {
        this.taskDesc = taskDesc;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getAssigni() {
        return assigni;
    }

    public void setAssigni(String assigni) {
        this.assigni = assigni;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }
}
