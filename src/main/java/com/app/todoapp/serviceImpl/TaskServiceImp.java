package com.app.todoapp.serviceImpl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.todoapp.dtos.TaskDto;
import com.app.todoapp.entity.Category;
import com.app.todoapp.entity.Task;
import com.app.todoapp.exception.NoTaskFound;
import com.app.todoapp.repository.CategoryRepository;
import com.app.todoapp.repository.TaskRepository;
import com.app.todoapp.service.TaskService;

@Service
public class TaskServiceImp implements TaskService {

	@Autowired
	private TaskRepository taskRepository;
	@Autowired
	private CategoryRepository categoryRepository;

	public List<Task> getAllTask() {
		// TODO Auto-generated method stub
		List<Task> tasks = taskRepository.findAll();
		return tasks;
	}

	@Override
	public Task addTask(Long categoryId, Task task) {

		Task savedTask = null;

		try {

			// 1️⃣ Category find karo
			Category category = categoryRepository.findById(categoryId).orElse(null);

//			System.out.println("category" + category);

			if (category != null) {

				task.setCategory(category);
				savedTask = taskRepository.save(task);
				category.getTasklist().add(savedTask);

			} else {

				if (task.getCategory() != null) {
					Category newCategory = task.getCategory();
					category = categoryRepository.save(newCategory);

					task.setCategory(newCategory);
					savedTask = taskRepository.save(task);
					category.getTasklist().add(savedTask);

//					Task newTask = new Task();
//					newTask.setTitle(task.getTitle());
//					newTask.setCompleted(task.getCompleted());
//					newTask.setCategory(category);
//					newCategory.getTasklist().add(newTask);
//					savedTask = taskRepository.save(newTask);

				}

				savedTask = taskRepository.save(task);
			}

		} catch (Exception ex) {

			System.out.println(ex.getMessage());

		}

		return savedTask;

	}

	@Override
	public TaskDto updateCategory(Long id, Category category) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteTask(Long id) {

		try {
			Task task = taskRepository.findById(id).orElseThrow(() -> new NoTaskFound("Task not found"));

			Category category = task.getCategory();

			if (category != null && category.getTasklist().contains(task)) {

				category.getTasklist().remove(task);

			}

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
	public Task editTask(Long id, Long categoryId, Task task) {

		Task exitingTask = null;
		Category category = null;
//		System.out.println("category="+task.getCategory().toString());

		try {

			exitingTask = taskRepository.findById(id).orElseThrow(() -> new NoTaskFound("Task Not Found"));
			Optional<Category> optCategory = categoryRepository.findById(categoryId);
			if (task.getTitle() != null) {
				exitingTask.setTitle(task.getTitle());

			}
			if (optCategory.isPresent()) {

				category = optCategory.get();

//				remove task from old categoryTaskList

				if (exitingTask.getCategory() != null) {

					if (!exitingTask.getCategory().getTasklist().isEmpty()) {

						exitingTask.getCategory().getTasklist().remove(exitingTask);
//                       add new category
						exitingTask.setCategory(category);
//				         adding task in newcategoryTaskList

						category.getTasklist().add(exitingTask);
					}

				}
				exitingTask.setCategory(category);
				category.getTasklist().add(exitingTask);

			} else if (task.getCategory() != null) {

//				if u want to add newcategory 
				Category newCategory = task.getCategory();
				newCategory = categoryRepository.save(newCategory);
				exitingTask.setCategory(newCategory);
				newCategory.getTasklist().add(exitingTask);

			}

		} catch (Exception ex) {

			System.out.println(ex.getMessage());

		}

		return taskRepository.save(exitingTask);
	}

}
