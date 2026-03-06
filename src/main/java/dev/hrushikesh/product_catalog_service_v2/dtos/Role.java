package dev.hrushikesh.product_catalog_service_v2.dtos;

import dev.hrushikesh.product_catalog_service_v2.models.BaseModel;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Entity
public class Role extends BaseModel {
    private String name;

//    @ManyToMany(mappedBy = "roles")
//    private List<User> users;
}
