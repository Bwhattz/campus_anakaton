package com.gabriel.campus_anakaton.controller;

import com.gabriel.campus_anakaton.model.Category;
import com.gabriel.campus_anakaton.dto.request.CategoryRequest;
import com.gabriel.campus_anakaton.dto.response.CategoryResponse;
import com.gabriel.campus_anakaton.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(@RequestBody @Valid CategoryRequest categoryRequest) {

        Category category = categoryRequest.toEntity();

        Category serviceCategory = categoryService.save(category);

        CategoryResponse categoryResponse = CategoryResponse.fromCategory(serviceCategory);

        return ResponseEntity.status(HttpStatus.CREATED).body(categoryResponse);
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getCategories() {

        List<CategoryResponse> listCategory = categoryService.findAll().stream()
                .map(CategoryResponse::fromCategory)
                .collect(Collectors.toList());

        return ResponseEntity.ok().body(listCategory);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<CategoryResponse> updateCategory(@PathVariable Long id, @RequestBody @Valid CategoryRequest categoryRequest) {

        Category updateCategoryEntity = categoryRequest.toEntity();

        updateCategoryEntity.setId(id);

        Category serviceCategory = categoryService.update(updateCategoryEntity);

        CategoryResponse categoryResponse = CategoryResponse.fromCategory(serviceCategory);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(categoryResponse);
    }

    @GetMapping(value = "/category/{categoryName}")
    public ResponseEntity<CategoryResponse> categoryName(@PathVariable String categoryName) {

        return categoryService.findByCategory(categoryName)
                .map(CategoryResponse::fromCategory)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping(value = "/category/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {

        categoryService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
