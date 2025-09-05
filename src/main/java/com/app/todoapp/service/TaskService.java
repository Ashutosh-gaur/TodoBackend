package com.app.todoapp.service;

import java.util.List;

import com.app.todoapp.entity.Task;

public interface TaskService {

	 List<Task> getAllTask();

	 void  addTask(Task task);

	List<Task> deleteTask(Long index);

	Task CompleteOrNotTask(Long id);

}
