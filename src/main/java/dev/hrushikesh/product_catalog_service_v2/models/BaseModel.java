package dev.hrushikesh.product_catalog_service_v2.models;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter

@MappedSuperclass
public class BaseModel {
    @Id
    long id;
    private Date createdAt;  // stores the data in epoch format
    private Date lastUpdatedAt;
    private State state;
}
