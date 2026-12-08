package com.kartzio.ecommerce.controller.category;

import com.kartzio.ecommerce.dto.CategoryResponseDTO;
import com.kartzio.ecommerce.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/public/categories")
public class PublicCategoryController {

    private final CategoryService categoryService;

    public PublicCategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<?> getAllCategories(){
        List<CategoryResponseDTO> categories = categoryService.getCategories();
        return ResponseEntity.ok(categories);
    }
}
