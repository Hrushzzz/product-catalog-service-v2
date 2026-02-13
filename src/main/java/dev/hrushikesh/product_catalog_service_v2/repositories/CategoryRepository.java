package dev.hrushikesh.product_catalog_service_v2.repositories;

import dev.hrushikesh.product_catalog_service_v2.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Override
    Optional<Category> findById(Long id);

    @Override
    List<Category> findAll();
}
