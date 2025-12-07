package org.example.springwithgraphql.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.springwithgraphql.model.dto.request.ProductRequest;
import org.example.springwithgraphql.model.dto.response.ProductResponse;
import org.example.springwithgraphql.model.entity.Category;
import org.example.springwithgraphql.model.entity.Product;
import org.example.springwithgraphql.repository.ProductRepository;
import org.example.springwithgraphql.service.CategoryService;
import org.example.springwithgraphql.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryService categoryService;
    @Override
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream().map(Product::toResponse).toList();
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {
         Category category= categoryService.getCategoryByIdInternal(request.getCategoryId());
        return productRepository.save(request.toEntity(category)).toResponse();
    }
}
