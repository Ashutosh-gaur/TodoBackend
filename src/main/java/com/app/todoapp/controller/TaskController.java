package com.app.todoapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.todoapp.dtos.TaskDto;
import com.app.todoapp.entity.Category;
import com.app.todoapp.entity.Task;
import com.app.todoapp.service.TaskService;

@RestController
@RequestMapping("/task")
public class TaskController {

	private TaskService taskService;

	TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@PostMapping("/addTask/{categoryId}")
	public ResponseEntity<Task> addTask(@PathVariable long categoryId, @RequestBody Task task) {

		Task savedTask = taskService.addTask(categoryId, task);
		ResponseEntity<Task> response = ResponseEntity.status(HttpStatus.CREATED).body(savedTask);

		return response;

	}

	@GetMapping("/getTasks")
	public ResponseEntity<List<Task>> getTasks() {

		List<Task> tasks = taskService.getAllTask();
		ResponseEntity<List<Task>> response = ResponseEntity.status(HttpStatus.OK).body(tasks);
		return response;

	}

	@DeleteMapping("deleteTask/{id}")
	public ResponseEntity<?> deleteTask(@PathVariable Long id) {

		taskService.deleteTask(id);

		return new ResponseEntity<>(HttpStatus.OK);

	}

	@PutMapping("changeTaskStatus/{id}")
	public ResponseEntity<?> isCompleteOrNotTask(@PathVariable Long id) {

		Task task = taskService.CompleteOrNotTask(id);

		return new ResponseEntity<>(task, HttpStatus.OK);

	}

	@PutMapping("updateCatagory/{id}")
	public ResponseEntity<TaskDto> updateCategory(@PathVariable Long id, @RequestBody Category category) {

		TaskDto task = taskService.updateCategory(id, category);
		if (task == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(task);
	}

	@PutMapping("editTask/{taskId}/{categoryId}")
	public ResponseEntity<Task> editTask(@PathVariable Long taskId, @PathVariable Long categoryId,
			@RequestBody Task updatedTask) {
		Task task = taskService.editTask(taskId, categoryId, updatedTask);

		return ResponseEntity.ok(task);
	}

}
