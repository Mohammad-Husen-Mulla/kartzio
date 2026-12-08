package com.kartzio.ecommerce.service;

import com.kartzio.ecommerce.dto.CategoryRequestDTO;
import com.kartzio.ecommerce.dto.CategoryResponseDTO;

import java.util.List;

public interface CategoryService {

    public CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO);

    public List<CategoryResponseDTO> getCategories();

    public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO categoryRequestDTO);

    public void deleteCategory(Long categoryID);
}
