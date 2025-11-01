package com.app.todoapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.todoapp.entity.Category;

public interface CategoryRepository extends JpaRepository<Category,Long> {

}
