package dev.hrushikesh.product_catalog_service_v2.services;

import dev.hrushikesh.product_catalog_service_v2.models.Product;

import java.util.List;

public interface IProductService {
    Product getProductById(Long id);
    List<Product> getAllProducts();
    Product createProduct(Product input);
    Product updateProduct(Product nput, Long productId);
    Product getProductBasedOnUserScope(Long productId, Long userId);
}