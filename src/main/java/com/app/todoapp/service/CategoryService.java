package com.app.todoapp.service;

import java.util.List;

import com.app.todoapp.entity.Category;

public interface CategoryService {

	public List<Category> getAllCategory();

	public Category add(Category category);

	public List<Category> deleteCategory(Long id);

}
