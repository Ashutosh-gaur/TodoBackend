package com.app.todoapp.service;

import java.util.List;

import com.app.todoapp.dtos.TaskDto;
import com.app.todoapp.entity.Category;
import com.app.todoapp.entity.Task;


public interface TaskService {

	 List<TaskDto> getAllTask();

	 void  addTask(Task task);

	 List<TaskDto>  deleteTask(Long index);

	TaskDto CompleteOrNotTask(Long id);

	TaskDto  updateCategory(Long id, Category category);

	TaskDto editTaskTitle(Long id, String title);

}
