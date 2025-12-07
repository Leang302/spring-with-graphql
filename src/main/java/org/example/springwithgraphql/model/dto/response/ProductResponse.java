package org.example.springwithgraphql.model.dto.response;

import org.example.springwithgraphql.model.entity.Category;

public record ProductResponse(
        Long id,
        String name,
        String description,
        CategoryResponse category
) {
}
