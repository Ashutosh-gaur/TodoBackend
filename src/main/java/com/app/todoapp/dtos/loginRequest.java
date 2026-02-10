package com.app.todoapp.dtos;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;


@Component
public class loginRequest {

	@NotBlank(message = "Username is required")
	@Column(unique = true)
	String username;
	@NotBlank(message = "Password is required")
	@Column(unique = true)
	String password;
	
	
	
	public String getUsername() {
		return this.username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return this.password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
}
