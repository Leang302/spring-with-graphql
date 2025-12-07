package org.example.springwithgraphql.controller;


import lombok.RequiredArgsConstructor;
import org.example.springwithgraphql.model.dto.request.ProductRequest;
import org.example.springwithgraphql.model.dto.response.ProductResponse;
import org.example.springwithgraphql.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;
    @GetMapping
    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts();
    }
    @PostMapping
    public ProductResponse createCategory(@RequestBody ProductRequest request) {
        return productService.createProduct(request);
    }
}
