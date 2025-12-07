package org.example.springwithgraphql.service;

import org.example.springwithgraphql.model.dto.request.CategoryRequest;
import org.example.springwithgraphql.model.dto.response.CategoryResponse;
import org.example.springwithgraphql.model.entity.Category;

import java.util.List;

public interface CategoryService {
    List<CategoryResponse> getAllCategories();

    CategoryResponse createCategory(CategoryRequest request);

    Category getCategoryByIdInternal(Long categoryId);

    CategoryResponse getCategoryById(Long id);
}
