package org.example.springwithgraphql.resolver;

import lombok.RequiredArgsConstructor;
import org.example.springwithgraphql.model.entity.Category;
import org.example.springwithgraphql.model.entity.Product;
import org.example.springwithgraphql.repository.CategoryRepository;
import org.example.springwithgraphql.repository.ProductRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.time.Instant;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProductQueryResolver {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @QueryMapping
    public List<Product> getAllProducts(String createdAfter, String createdBefore,
                                        String updatedAfter, String updatedBefore) {
        Instant createdAfterInstant = createdAfter != null ? Instant.parse(createdAfter) : null;
        Instant createdBeforeInstant = createdBefore != null ? Instant.parse(createdBefore) : null;
        Instant updatedAfterInstant = updatedAfter != null ? Instant.parse(updatedAfter) : null;
        Instant updatedBeforeInstant = updatedBefore != null ? Instant.parse(updatedBefore) : null;

        // Example: filter only by createdDate
        if (createdAfterInstant != null && createdBeforeInstant != null) {
            return productRepository.findByCreatedDateBetween(createdAfterInstant, createdBeforeInstant);
        } else if (createdAfterInstant != null) {
            return productRepository.findByCreatedDateAfter(createdAfterInstant);
        } else if (createdBeforeInstant != null) {
            return productRepository.findByCreatedDateBefore(createdBeforeInstant);
        }

        // Similarly for updatedDate
        if (updatedAfterInstant != null && updatedBeforeInstant != null) {
            return productRepository.findByLastModifiedDateBetween(updatedAfterInstant, updatedBeforeInstant);
        } else if (updatedAfterInstant != null) {
            return productRepository.findByLastModifiedDateAfter(updatedAfterInstant);
        } else if (updatedBeforeInstant != null) {
            return productRepository.findByLastModifiedDateBefore(updatedBeforeInstant);
        }

        return productRepository.findAll();
    }

    @QueryMapping
    public Category categoryById(@Argument Long id) {
        return categoryRepository.findById(id).orElse(null);
    }
}
