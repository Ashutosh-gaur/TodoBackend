package com.app.todoapp.dtos;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;



public class PasswordChangeRequest {
	
	
	@NotBlank
	private String oldPassword;

	@NotBlank(message = "New Password is required")
	@Size(min = 6, message = "Password must be at least 6 characters")
	private String newPassword;
	
	@NotBlank
	private String confirmPassword;

	public String getOldPassword() {
		return oldPassword;
	}

	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}

	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

	

}
