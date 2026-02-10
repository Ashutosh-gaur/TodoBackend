package com.app.todoapp.serviceImpl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.todoapp.dtos.TaskDto;
import com.app.todoapp.dtos.TaskEditRequest;
import com.app.todoapp.entity.Category;
import com.app.todoapp.entity.Task;
import com.app.todoapp.entity.UserEntity;
import com.app.todoapp.exception.NoTaskFound;
import com.app.todoapp.repository.CategoryRepository;
import com.app.todoapp.repository.TaskRepository;
import com.app.todoapp.repository.UserRepository;
import com.app.todoapp.service.TaskService;
import com.app.todoapp.service.UserService;

@Service
public class TaskServiceImp implements TaskService {

	@Autowired
	private TaskRepository taskRepository;
	@Autowired
	private CategoryRepository categoryRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	UserService userService;

	public List<Task> getAllTask() {
		UserEntity user = userService.getLoginUser();
		List<Task> tasks = user.getTaskList();
		return tasks;
	}

	@Override
	public Task addTask(Long CategoryId, Task task) {

		Task savedTask = null;

		try {

			// 1️⃣ Category find karo
			Category category = categoryRepository.findById(CategoryId).orElse(null);

			UserEntity user = userService.getLoginUser();

			if (category != null && user != null) {

				task.setCategory(category);
				task.setUser(user);
				savedTask = taskRepository.save(task);
				category.getTasklist().add(savedTask);
				user.getTaskList().add(savedTask);
				userRepository.save(user);

			}

			else {

				task.setUser(user);
				savedTask = taskRepository.save(task);
				user.getTaskList().add(savedTask);
				userRepository.save(user);

			}

		} catch (Exception ex) {

			System.out.println(ex.getMessage());

		}

		return savedTask;

	}

	@Override
	public void deleteTask(Long id) {

		try {
			Task task = taskRepository.findById(id).orElseThrow(() -> new NoTaskFound("Task not found"));

			Category category = task.getCategory();
			UserEntity user = userService.getLoginUser();

			if (category != null && category.getTasklist().contains(task)) {

				category.getTasklist().remove(task);
				user.getTaskList().remove(task);

			}

			user.getTaskList().remove(task);
			taskRepository.deleteById(id);

		} catch (Exception ex) {

			System.out.println(ex.getMessage());

		}

	}

	@Override
	public Task CompleteOrNotTask(Long id) {

		Task task = null;

		try {
			task = taskRepository.findById(id).orElseThrow(() -> new NoTaskFound("Task Not Found"));

			try {

				if ("false".equals(task.getCompleted())) {
					task.setCompleted("true");
				} else {
					task.setCompleted("false");
				}

			} catch (Exception ex) {
				System.out.println(ex.getMessage());

			}

			return taskRepository.save(task);

		} catch (Exception ex) {

			System.out.println(ex.getMessage());

		}

		return taskRepository.save(task);

	}

	@Override
	public void editTask(Long taskId, TaskEditRequest updatedTask) {

		Task exitingTask = null;
		Category category = null;

		
		System.out.println("updatedCategory"+updatedTask.getCategoryId());
		System.out.println("updatedTitle"+updatedTask.getTitle());

		try {

			exitingTask = taskRepository.findById(taskId).orElseThrow(() -> new NoTaskFound("Task Not Found"));
			Optional<Category> optCategory = categoryRepository.findById(updatedTask.getCategoryId());
			if (updatedTask.getTitle() != null) {

				exitingTask.setTitle(updatedTask.getTitle());

			}
			
			 if(optCategory.isPresent()) { 
				 category=optCategory.get();
				 
				 
				 if (exitingTask.getCategory() != null) {
					 
					 category.getTasklist().remove( exitingTask);
					 exitingTask.setCategory(category);
					 category.getTasklist().add(exitingTask);
					 
					 
				 }
				 else {
					 exitingTask.setCategory(category);
					 category.getTasklist().add(exitingTask);
					 
				 }
				 	 		 
			 }
			 taskRepository.save(exitingTask);
		} catch (Exception ex) {

			System.out.println(ex.getMessage());

		}

	}

	

}
