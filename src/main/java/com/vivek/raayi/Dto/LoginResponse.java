package com.vivek.raayi.Dto;

import com.vivek.raayi.entity.User;

public class LoginResponse {
	 private String token;
	    private String message;
	    private User user;

	    public LoginResponse(String message, User user, String token) {
	        this.message = message;
	        this.user = user;
	        this.token = token;
	    }

	    // Getters & Setters
	    public String getMessage() { return message; }
	    public void setMessage(String message) { this.message = message; }

	    public User getUser() { return user; }
	    public void setUser(User user) { this.user = user; }

	    public String getToken() { return token; }
	    public void setToken(String token) { this.token = token; }
}
