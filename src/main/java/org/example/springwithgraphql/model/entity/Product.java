package org.example.springwithgraphql.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.springwithgraphql.model.dto.response.ProductResponse;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity(name = "products")
@Table(name = "PRODUCT")
public class Product extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 100)
    private String name;
    @Column(length = 100)
    private String description;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public ProductResponse toResponse() {
        return new ProductResponse(this.id, this.name, this.description, category.toResponse());
    }
}
