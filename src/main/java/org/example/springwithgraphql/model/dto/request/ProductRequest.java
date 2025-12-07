package org.example.springwithgraphql.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.springwithgraphql.model.entity.Category;
import org.example.springwithgraphql.model.entity.Product;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductRequest {
    private String name;
    private String description;
    private Long categoryId;
    public Product toEntity(Category category) {
        return Product.builder()
                .name(name)
                .description(description)
                .category(category)
                .build();
    }
}
