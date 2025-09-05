package com.app.todoapp.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.todoapp.entity.Task;
import com.app.todoapp.repository.TaskRepository;
import com.app.todoapp.service.TaskService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManager;

@Service
public class TaskServiceImp implements TaskService {

	@Autowired
	private TaskRepository taskRepository;
	

	public List<Task> getAllTask() {
		// TODO Auto-generated method stub
		return taskRepository.findAll();
	}

	public void addTask(Task task) {
		
		
		taskRepository.save(task);

	}

	@Override
	public List<Task> deleteTask(Long id) {
		taskRepository.deleteById(id);

		return taskRepository.findAll();
	}

	@Transactional
	@Override
	public Task CompleteOrNotTask(Long id) {

		try {

			Task task = taskRepository.findById(id).orElseThrow();

			if (!task.isCompleted()) {

				task.setCompleted(true);

				return taskRepository.save(task);
			}

			if (task.isCompleted()) {
				task.setCompleted(false);
				return taskRepository.save(task);

			}

		} catch (Exception ex) {
			System.out.println(ex.getMessage());

		}
		return null;

	}

}
