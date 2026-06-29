package com.apjsoftwares.service;

import java.util.List;

import com.apjsoftwares.dto.CategoryDto;
import com.apjsoftwares.dto.CategoryResponse;
import com.apjsoftwares.entity.Category;

public interface CategoryService {

	public boolean saveCategory(CategoryDto categoryDto);
	public List<CategoryDto> getAllCategory();
	public List<CategoryResponse> getActiveCategory();
	public CategoryDto getcategoryById(Integer id);
	public Boolean deleteCategory(Integer id);
}
