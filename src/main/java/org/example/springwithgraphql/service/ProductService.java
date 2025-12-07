package org.example.springwithgraphql.service;

import org.example.springwithgraphql.model.dto.request.ProductRequest;
import org.example.springwithgraphql.model.dto.response.CategoryResponse;
import org.example.springwithgraphql.model.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {
    List<ProductResponse> getAllProducts();

    ProductResponse createProduct(ProductRequest request);
}
