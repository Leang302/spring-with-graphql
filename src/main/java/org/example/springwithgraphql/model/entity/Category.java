package org.example.springwithgraphql.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.springwithgraphql.model.dto.response.CategoryResponse;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity(name = "categories")
@Table(name = "CATEGORY")
public class Category extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 100)
    private String name;
    @Column(length = 100)
    private String description;
    @OneToMany(mappedBy = "category")
    private Set<Product> products;

    public CategoryResponse toResponse() {
        return new CategoryResponse(
                id,name,description
        );
    }
}
