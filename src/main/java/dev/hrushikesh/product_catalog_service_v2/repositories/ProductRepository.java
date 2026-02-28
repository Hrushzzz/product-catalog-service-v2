package dev.hrushikesh.product_catalog_service_v2.repositories;

import dev.hrushikesh.product_catalog_service_v2.models.Product;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findById(Long id);

    List<Product> findAll();

    @Override
    @NonNull
    Product save(Product product);

    List<Product> findByPriceBetween(Double low, Double high);

    // Order by Price ::
    List<Product> findAllByOrderByPrice();

    @Query("SELECT p.description FROM Product p WHERE p.id = :id")   // HibernateQueryLanguage
    String findDescriptionWhereIdIs(@Param("id") Long id);
    /*
    SELECT description FROM products WHERE id = {x};
     */

    Page<Product> findByName(String name, Pageable pageable);
    /*
    Pageable is an interface which has methods like getPageNo and
            getPageSize which can be used,

            PageRequest is one of Pageable implementations
    */
}
