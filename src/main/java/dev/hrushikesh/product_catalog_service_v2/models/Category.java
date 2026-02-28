package dev.hrushikesh.product_catalog_service_v2.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.List;

@Setter
@Getter

@Entity
public class Category extends BaseModel {
    private String name;
    private String description;

    @OneToMany(mappedBy = "category", fetch = FetchType.LAZY)
    // mappedBy tells Hibernate: “I am NOT the owner — Product owns the relation”
    @Fetch(FetchMode.SELECT)
    @JsonBackReference
    /*
    whenever somebody fetches a product,
    don't recursively add category products back
     */
    @BatchSize(size = 20) // We are going to decide batch size based on data analysis
    private List<Product> products;
}

/*
Product : Category
    1   :  1
    M   :  1
    M   :  1


  100K categories
  approx 1 category has 100 products
  100K categories + 10^7  products = ~1M records
  1 record = 100 bytes
    100M bytes = 100 MB


  Whenever we fetch collections, EAGER fetch is a very bad choice
  because a lot of data at once will be brought to our working memory/RAM
  which may potentially crash your application.

  Never use eager in collections


  1. LAZY + SUB_SELECT = 2 queries
    a. bringing all categories
    b. bringing all products for each category (Can lead to memory explosion)

  2. use batch size (recommended)
    a. bring all categories in first query
    b. you'll run N/Batch size queries to bring products
      i.e. 100K/1500 = ~67 queries

     Try batch size with join
 */

/*
when you fetch an object from db, all list types are fetched lazily by default,
so they are not fetched until you call the getter method of that list.
 */
