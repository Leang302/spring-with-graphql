package org.example.springwithgraphql.controller;

import lombok.RequiredArgsConstructor;
import org.example.springwithgraphql.model.dto.request.CategoryRequest;
import org.example.springwithgraphql.model.dto.response.CategoryResponse;
import org.example.springwithgraphql.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    public List<CategoryResponse> getCategories() {
        return categoryService.getAllCategories();
    }
    @PostMapping
    public CategoryResponse createCategory(@RequestBody CategoryRequest request) {
        return categoryService.createCategory(request);
    }
}
