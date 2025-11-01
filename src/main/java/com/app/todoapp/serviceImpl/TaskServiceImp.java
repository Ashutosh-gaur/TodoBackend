package com.app.todoapp.serviceImpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.app.todoapp.dtos.TaskDto;
import com.app.todoapp.entity.Category;
import com.app.todoapp.entity.Task;
import com.app.todoapp.repository.TaskRepository;
import com.app.todoapp.service.TaskService;


@Service
public class TaskServiceImp implements TaskService {

	@Autowired
	private TaskRepository taskRepository;

	public List<TaskDto> getAllTask() {
		// TODO Auto-generated method stub
		List<Task> tasks = taskRepository.findAll();
		return tasks.stream().map(task -> {
			TaskDto dto = new TaskDto();
			dto.setId(task.getId());
			dto.setTitle(task.getTitle());
			dto.setCompleted(task.getCompleted());

			// handle category (avoid null pointer)
			if (task.getCategory() != null) {
				dto.setCategoryId(task.getCategory().getId());
				dto.setCategoryName(task.getCategory().getName());
			}

			return dto;
		}).collect(Collectors.toList());
	}

	@Override
	public void addTask(Task task) {
		if (task.getCategory() != null && task.getCategory().getId() == null) {
			if(task.getCategory()!=null) {
				
				task.setCategory(task.getCategory());
			}
		}
		taskRepository.save(task);

		
	
		
	}

	@Override
	public List<TaskDto> deleteTask(Long id) {
		taskRepository.deleteById(id);

		List<Task> tasks = taskRepository.findAll();
		return tasks.stream().map(task -> {
			TaskDto dto = new TaskDto();
			dto.setId(task.getId());
			dto.setTitle(task.getTitle());
			dto.setCompleted(task.getCompleted());

			// handle category (avoid null pointer)
			if (task.getCategory() != null) {
				dto.setCategoryId(task.getCategory().getId());
				dto.setCategoryName(task.getCategory().getName());
			}

			return dto;
		}).collect(Collectors.toList());

	}

	@Override
	public TaskDto CompleteOrNotTask(Long id) {

		Task task = taskRepository.findById(id).orElseThrow();
		try {

			if ("false".equals(task.getCompleted())) {
				task.setCompleted("true");
			} else {
				task.setCompleted("false");
			}

		} catch (Exception ex) {
			System.out.println(ex.getMessage());

		}
		
		Task savedTask=taskRepository.save(task);
		TaskDto dto=new TaskDto();
		
		dto.setId(savedTask.getId());
		dto.setTitle(savedTask.getTitle());
		dto.setCompleted(savedTask.getCompleted());
		if(savedTask.getCategory()!=null) {
			
			dto.setCategoryName(savedTask.getCategory().getName());
			dto.setCategoryId(savedTask.getCategory().getId());
		}
		
		return dto;

	}

	@Override
	public TaskDto updateCategory(Long id, Category category) {
		Optional<Task> optionalTask = taskRepository.findById(id);

		if (optionalTask.isEmpty()) {
			throw new RuntimeException("Task not found");

		}

		Task task = optionalTask.get();
		Category existingCategory = task.getCategory();

		if (existingCategory != null) {
			existingCategory.setName(category.getName());
		}

		else {
			task.setCategory(category);
		}

		Task savedTask=taskRepository.save(task);
		TaskDto dto=new TaskDto();
		
		dto.setId(savedTask.getId());
		dto.setTitle(savedTask.getTitle());
		dto.setCompleted(savedTask.getCompleted());
		dto.setCategoryName(savedTask.getCategory().getName());
		dto.setCategoryId(savedTask.getCategory().getId());
		
		return dto;

	}

	@Override
	public TaskDto editTaskTitle(Long id, String newTitle) {
		Optional<Task> opt = taskRepository.findById(id);
		if (opt.isEmpty())
			return null;

		Task existing = opt.get();
		existing.setTitle(newTitle);
		
		
		Task savedTask=taskRepository.save(existing);
		TaskDto dto=new TaskDto();
		
		dto.setId(savedTask.getId());
		dto.setTitle(savedTask.getTitle());
		dto.setCompleted(savedTask.getCompleted());
		
		if (savedTask.getCategory() != null) {
		    dto.setCategoryName(savedTask.getCategory().getName());
		    dto.setCategoryId(savedTask.getCategory().getId());
		}

		
		
		return dto;
	}

}
