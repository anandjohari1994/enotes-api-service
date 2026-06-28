package com.apjsoftwares.service;

import java.util.List;

import com.apjsoftwares.entity.Category;

public interface CategoryService {

	public boolean saveCategory(Category category);
	public List<Category> getAllCategory();
}
