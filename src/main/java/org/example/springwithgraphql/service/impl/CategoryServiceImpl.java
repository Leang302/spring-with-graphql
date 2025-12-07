package org.example.springwithgraphql.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.springwithgraphql.model.dto.request.CategoryRequest;
import org.example.springwithgraphql.model.dto.response.CategoryResponse;
import org.example.springwithgraphql.model.entity.Category;
import org.example.springwithgraphql.repository.CategoryRepository;
import org.example.springwithgraphql.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl   implements CategoryService {
    private final CategoryRepository categoryRepository;
    @Override
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream().map(Category::toResponse).toList();
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        return categoryRepository.save(request.toEntity()).toResponse();
    }

    @Override
    public Category getCategoryByIdInternal(Long categoryId) {
        return categoryRepository.findById(categoryId).orElse(null);
    }

    @Override
    public CategoryResponse getCategoryById(Long id) {
        return categoryRepository.findById(id).get().toResponse();
    }
}
