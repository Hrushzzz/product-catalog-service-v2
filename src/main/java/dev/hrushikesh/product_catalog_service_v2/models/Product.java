package dev.hrushikesh.product_catalog_service_v2.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import dev.hrushikesh.product_catalog_service_v2.dtos.CategoryDTO;
import dev.hrushikesh.product_catalog_service_v2.dtos.FakestoreProductDTO;
import dev.hrushikesh.product_catalog_service_v2.dtos.ProductDTO;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

@Entity
public class Product extends BaseModel {
    private String name;
    private String description;
    private double price;
    private String imageUrl;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="category_id")
    @JsonManagedReference
    private Category category;
    /*
    product :
    {
        "category " : {
                "products" :
                        {
                               "category" :

     */

    /*
    JsonManagedReference and JsonBackReference
     */

    public ProductDTO convertToProductDTO(Product product) {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(product.getId());
        productDTO.setName(product.getName());
        productDTO.setDescription(product.getDescription());
        productDTO.setPrice(product.getPrice());
        productDTO.setImageUrl(product.getImageUrl());
        if (product.getCategory() != null) {
            CategoryDTO categoryDTO = new CategoryDTO();
            categoryDTO.setName(product.getCategory().getName());
            categoryDTO.setId(product.getCategory().getId());
            categoryDTO.setDescription(product.getCategory().getDescription());
            productDTO.setCategoryDTO(categoryDTO);
        }
        return productDTO;
    }

    public FakestoreProductDTO convertToFakeStoreProduct() {
        FakestoreProductDTO fakeStoreProductDTO = new FakestoreProductDTO();
        fakeStoreProductDTO.setId(this.getId());
        fakeStoreProductDTO.setTitle(this.getName());
        fakeStoreProductDTO.setDescription(this.getDescription());
        fakeStoreProductDTO.setPrice(this.getPrice());
        fakeStoreProductDTO.setImage(this.getImageUrl());
        if (this.getCategory() != null) {
            fakeStoreProductDTO.setCategory(this.getCategory().getName());
        }
        return fakeStoreProductDTO;
    }
}

/*
Product : Category
   1    :    1
   M    :    1
 M : 1 => gets converted to foreign key constraints
 */
