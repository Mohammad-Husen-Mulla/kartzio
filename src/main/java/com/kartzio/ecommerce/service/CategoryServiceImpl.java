package com.kartzio.ecommerce.service;

import com.kartzio.ecommerce.constants.MessageConstants;
import com.kartzio.ecommerce.dto.CategoryRequestDTO;
import com.kartzio.ecommerce.dto.CategoryResponseDTO;
import com.kartzio.ecommerce.exception.category.CategoryNotFoundException;
import com.kartzio.ecommerce.model.Category;
import com.kartzio.ecommerce.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }


    @Override
    public CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO) {

        Category category = mapToCategory(categoryRequestDTO);

        Category savedCategory = categoryRepository.save(category);

        return mapToCategoryResponse(savedCategory);
    }

    @Override
    public List<CategoryResponseDTO> getCategories() {

        List<Category> categories = categoryRepository.findAll();

        return categories.stream().map(this::mapToCategoryResponse).toList();
    }

    @Override
    public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO categoryRequestDTO) {

        Category category = categoryRepository
                .findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(MessageConstants.RESOURCE_NOT_FOUND));

        category.setCategoryName(categoryRequestDTO.getCategoryName());

        Category updatedcategory = categoryRepository.save(category);
        return mapToCategoryResponse(updatedcategory);
    }

    @Override
    public void deleteCategory(Long categoryID) {

        Category category = categoryRepository
                .findById(categoryID)
                .orElseThrow(() -> new CategoryNotFoundException(MessageConstants.RESOURCE_NOT_FOUND));

        categoryRepository.delete(category);
    }

    private Category mapToCategory(CategoryRequestDTO categoryRequestDTO){
        return new Category(categoryRequestDTO.getCategoryName());
    }

    private CategoryResponseDTO mapToCategoryResponse(Category category){
        return new CategoryResponseDTO(category.getCategoryId(), category.getCategoryName());
    }
}
