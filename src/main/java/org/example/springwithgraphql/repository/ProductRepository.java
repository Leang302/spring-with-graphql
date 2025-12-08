package org.example.springwithgraphql.repository;

import org.example.springwithgraphql.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCreatedDateBetween(Instant start, Instant end);
    List<Product> findByLastModifiedDateBetween(Instant start, Instant end);
    List<Product> findByCreatedDateAfter(Instant start);
    List<Product> findByCreatedDateBefore(Instant end);
    List<Product> findByLastModifiedDateAfter(Instant start);
    List<Product> findByLastModifiedDateBefore(Instant end);
}
