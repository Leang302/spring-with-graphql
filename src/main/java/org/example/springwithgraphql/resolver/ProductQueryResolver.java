package org.example.springwithgraphql.resolver;

import lombok.RequiredArgsConstructor;
import org.example.springwithgraphql.model.entity.Category;
import org.example.springwithgraphql.model.entity.Product;
import org.example.springwithgraphql.repository.CategoryRepository;
import org.example.springwithgraphql.repository.ProductRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProductQueryResolver {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @QueryMapping
    public List<Product> allProducts() {
        return productRepository.findAll();
    }

    @QueryMapping
    public Category categoryById(@Argument Long id) {
        return categoryRepository.findById(id).orElse(null);
    }
}
