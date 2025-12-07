package org.example.springwithgraphql.model.dto.response;

public record CategoryResponse(
        Long id,
        String name,
        String description
) {
}
