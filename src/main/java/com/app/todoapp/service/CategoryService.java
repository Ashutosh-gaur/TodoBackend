package com.app.todoapp.service;

import com.app.todoapp.entity.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryService {

	public List<Category> getAllCategory();

	public Category add(Category category);

	public List<Category> deleteCategory(Long id);

	Category getCategory(Long id);

	public Category updateCategory(Long id, Category category);

}
