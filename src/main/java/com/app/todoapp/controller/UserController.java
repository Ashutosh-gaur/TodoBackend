package com.app.todoapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.app.todoapp.dtos.PasswordChangeRequest;
import com.app.todoapp.dtos.UserProfileDto;
import com.app.todoapp.dtos.loginRequest;
import com.app.todoapp.entity.Task;
import com.app.todoapp.entity.UserEntity;
import com.app.todoapp.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService userService;

	@PostMapping("/register_user")
	public ResponseEntity<UserEntity> save(@Valid @RequestBody UserEntity user) {

		if (user.getRoles().isEmpty()) {

			List<String> roles = new ArrayList<>();
			roles.add("USER");
			user.setRoles(roles);
		}
		return new ResponseEntity<>(userService.createUser(user), HttpStatus.OK);
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody loginRequest credential) {

		String data = userService.verify(credential);
//		System.out.println(data);

		Map<String, String> tokenContainer = new HashMap<>();
		tokenContainer.put("token", data);

		return new ResponseEntity<>(tokenContainer, HttpStatus.OK);

	}

//	ADMIN
	@DeleteMapping("/delete_user/{id}")
	public ResponseEntity<List<UserEntity>> deleteUser(@PathVariable Long id) {
		return new ResponseEntity<>(userService.deleteUser(id), HttpStatus.OK);

	}

//	ADMIN
	@GetMapping("/getAllUser")
	public ResponseEntity<List<UserEntity>> getAll() {
		return new ResponseEntity<>(userService.getUsers(), HttpStatus.OK);
	}

	@GetMapping("/getLoginUser")
	public ResponseEntity<UserEntity> getLogin() {
		return new ResponseEntity<>(userService.getLoginUser(), HttpStatus.OK);
	}

	@PutMapping("/updateProfile")
	public ResponseEntity<UserEntity> updateProfile(@Valid @RequestBody UserProfileDto user) {
		return new ResponseEntity<>(userService.updateUserProfile(user), HttpStatus.OK);
	}

	@PutMapping("/updatePassword")
	public ResponseEntity<?> updatePassword(@Valid @RequestBody PasswordChangeRequest passwordRequest) {
		
		System.out.println("passwordRequest= "+passwordRequest);

		userService.updateUserPassword(passwordRequest);

		
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@GetMapping("/debug/user")
	public ResponseEntity<String> debug() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return ResponseEntity.ok("User: " + auth.getName() + ", Authenticated: " + auth.isAuthenticated());
	}
}
