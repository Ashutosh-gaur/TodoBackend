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
@RequestMapping("task")
public class TaskController {

	private TaskService taskService;

	TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@PostMapping("addTask")
	public ResponseEntity<Task> addTask(@RequestBody Task task) {

		taskService.addTask(task);
		ResponseEntity<Task> response = ResponseEntity.status(HttpStatus.CREATED).body(task);

		return response;

	}

	@GetMapping("getTasks")
	public ResponseEntity<List<TaskDto>> getTasks() {

		List<TaskDto> tasks = taskService.getAllTask();
		ResponseEntity<List<TaskDto>> response = ResponseEntity.status(HttpStatus.OK).body(tasks);
		return response;

	}

	@DeleteMapping("deleteTask/{id}")
	ResponseEntity<List<TaskDto>> deleteTask(@PathVariable Long id) {

		List<TaskDto> filteredList = taskService.deleteTask(id);
		ResponseEntity<List<TaskDto>> response = ResponseEntity.status(HttpStatus.OK).body(filteredList);
		return response;

	}

	@PutMapping("updateTask/{id}")
	public ResponseEntity<TaskDto> isCompleteOrNotTask(@PathVariable Long id) {

		TaskDto task = taskService.CompleteOrNotTask(id);
		if (task == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(task);
	}

	@PutMapping("updateCatagory/{id}")
	public ResponseEntity<TaskDto> updateCategory(@PathVariable Long id, @RequestBody Category category) {

		TaskDto task = taskService.updateCategory(id, category);
		if (task == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(task);
	}

	@PutMapping("editTask/{id}")
	public ResponseEntity<TaskDto> editTaskTitle(@PathVariable Long id, @RequestBody Task updatedTask) {
		TaskDto task = taskService.editTaskTitle(id, updatedTask.getTitle());
		if (task == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			
		}
		return ResponseEntity.ok(task);
	}

}
