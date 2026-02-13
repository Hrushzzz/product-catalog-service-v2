package dev.hrushikesh.product_catalog_service_v2.dtos;

import dev.hrushikesh.product_catalog_service_v2.models.Category;
import dev.hrushikesh.product_catalog_service_v2.models.Product;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class FakestoreProductDTO {
    private Long id;
    private String title;
    private String description;
    private String image;
    private Double price;
    private String category;

    public Product convertToProduct(FakestoreProductDTO fakestoreProductDTO) {
        Product product = new Product();
        product.setId(fakestoreProductDTO.getId());
        product.setName(fakestoreProductDTO.getTitle());
        product.setDescription(fakestoreProductDTO.getDescription());
        product.setImageUrl(fakestoreProductDTO.getImage());
        product.setPrice(fakestoreProductDTO.getPrice());

        // Category is a String in FakeStore,
        // But in our Product, Category is an Object
        Category category = new Category();
        category.setName(fakestoreProductDTO.getCategory());
        product.setCategory(category);
        return product;
    }
}
