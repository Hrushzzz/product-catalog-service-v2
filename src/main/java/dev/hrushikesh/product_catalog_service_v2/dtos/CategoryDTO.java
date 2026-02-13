package dev.hrushikesh.product_catalog_service_v2.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class CategoryDTO {
    private Long id;
    private String name;
    private String description;
}
