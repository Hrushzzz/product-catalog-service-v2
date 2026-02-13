package dev.hrushikesh.product_catalog_service_v2.dtos;

import dev.hrushikesh.product_catalog_service_v2.models.Category;
import dev.hrushikesh.product_catalog_service_v2.models.Product;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private CategoryDTO categoryDTO;
    private Double price;
    private String imageUrl;

    public Product convertToProduct() {
        Product product = new Product();
        product.setId(this.getId());
        product.setName(this.getName());
        product.setDescription(this.getDescription());
        product.setPrice(this.getPrice());
        product.setImageUrl(this.getImageUrl());
        if (this.getCategoryDTO() != null) {
            Category category = new Category();
            category.setId(this.getCategoryDTO().getId());
            category.setName(this.getCategoryDTO().getName());
            category.setDescription(this.getCategoryDTO().getDescription());
            product.setCategory(category);
        }
        return product;
    }
}
