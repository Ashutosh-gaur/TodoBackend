package com.app.todoapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.todoapp.entity.Category;
import com.app.todoapp.service.CategoryService;

@RestController
@RequestMapping("/category")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;

	@GetMapping("/getAll")
	public List<Category> getAllCategories() {
		return categoryService.getAllCategory();
	}

	@PostMapping("/addCategory")
	public Category addCategory(@RequestBody Category category) {
		return categoryService.add(category);
	}

	@DeleteMapping("/deleteCategory/{id}")
	public List<Category> deleteCategory(@PathVariable Long id) {
		List<Category> filteredCategory = categoryService.deleteCategory(id);
		return filteredCategory;
	}
}
