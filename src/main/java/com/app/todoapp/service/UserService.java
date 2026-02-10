package com.app.todoapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.todoapp.dtos.PasswordChangeRequest;
import com.app.todoapp.dtos.UserProfileDto;
import com.app.todoapp.dtos.loginRequest;
import com.app.todoapp.entity.UserEntity;
import com.app.todoapp.repository.UserRepository;
import com.app.todoapp.utils.JwtUtils;

import jakarta.validation.Valid;

@Service
public class UserService {

	@Autowired
	UserRepository userRepo;

	@Autowired
	PasswordEncoder encoder;

	@Autowired
	AuthenticationManager authManager;

	public UserEntity createUser(UserEntity user) {

		user.setPassword(encoder.encode(user.getPassword()));

		return userRepo.save(user);
	}

	public List<UserEntity> deleteUser(Long id) {

		userRepo.deleteById(id);

		return userRepo.findAll();

	}

	public List<UserEntity> getUsers() {
		return userRepo.findAll();
	}

	public String verify(loginRequest credential) {

		Authentication auth = authManager.authenticate(
				new UsernamePasswordAuthenticationToken(credential.getUsername(), credential.getPassword()));

		if (auth != null && auth.isAuthenticated()) {
			return JwtUtils.generateToken(credential.getUsername());
		}

		throw new RuntimeException("credential invalid");
	}

	public UserEntity getLoginUser() {

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String username = auth.getName();
		UserEntity user = userRepo.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

		return user;

	}

	@Transactional
	public UserEntity updateUserProfile(UserProfileDto user) {

		String username = getLoginUser().getUsername();
		UserEntity dbUser = userRepo.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
		dbUser.setEmail(user.getEmail());
		return dbUser;

	}

	public void updateUserPassword(PasswordChangeRequest passwordRequest) {

		String username = getLoginUser().getUsername();
		UserEntity dbUser = userRepo.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

//		old password verification

		if (!encoder.matches(passwordRequest.getOldPassword(), dbUser.getPassword())) {

			throw new RuntimeException("Current Password is Incorrect");

		}

		if (!passwordRequest.getNewPassword().equals(passwordRequest.getConfirmPassword())) {

			throw new RuntimeException("Password does not matches");

		}

		String encodedPassword = encoder.encode(passwordRequest.getNewPassword());

		dbUser.setPassword(encodedPassword);
		userRepo.save(dbUser);

	}
}
