package com.app.todoapp.serviceImpl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.todoapp.entity.Category;
import com.app.todoapp.entity.Task;
import com.app.todoapp.repository.CategoryRepository;
import com.app.todoapp.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

	@Autowired
	CategoryRepository categoryrepository;

	@Override
	public List<Category> getAllCategory() {

		return categoryrepository.findAll();

	}

	@Override
	public Category add(Category category) {
		return categoryrepository.save(category);
	}

	@Override
	public List<Category> deleteCategory(Long id) {

		if (!categoryrepository.existsById(id)) {

			throw new NoSuchElementException("Category Not Found");

		} else {

			Optional<Category> optCategory = categoryrepository.findById(id);
			Category category = optCategory.get();
			List<Task> taskList = category.getTasklist();

			for (Task task : taskList) {

				task.setCategory(null);

			}

			taskList.clear();
			categoryrepository.save(category);

			categoryrepository.deleteById(id);
		}

		return categoryrepository.findAll();
	}

	@Override
	public Category getCategory(Long id) {
		// TODO Auto-generated method stub

		return categoryrepository.findById(id).orElseThrow(() -> new NoSuchElementException("Category Not Found"));

	}

	@Override
	public Category updateCategory(Long id, Category category) {
		// TODO Auto-generated method stub
		return null;
	}

}
