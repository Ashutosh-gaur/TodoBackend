package com.app.todoapp.service;

import java.util.List;

import com.app.todoapp.dtos.TaskDto;
import com.app.todoapp.dtos.TaskEditRequest;
import com.app.todoapp.entity.Category;
import com.app.todoapp.entity.Task;

public interface TaskService {

	List<Task> getAllTask();

	void deleteTask(Long id);

	Task CompleteOrNotTask(Long id);

	Task addTask(Long categoryId, Task task);

	void editTask(Long id,  TaskEditRequest task);

}
