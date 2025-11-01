package com.app.todoapp.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.todoapp.entity.Category;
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
		categoryrepository.deleteById(id);
		
		return categoryrepository.findAll();
	}

}
