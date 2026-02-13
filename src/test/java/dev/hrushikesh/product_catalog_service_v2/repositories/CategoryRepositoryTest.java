package dev.hrushikesh.product_catalog_service_v2.repositories;

import dev.hrushikesh.product_catalog_service_v2.models.Category;
import dev.hrushikesh.product_catalog_service_v2.models.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    @Transactional
    public void NPlusOne() {
        /*
        Scenario where you want to fetch all categories along with corresponding products
         */
        List<Category> categories = categoryRepository.findAll();
        /*
        Assume there are N categories, tell me how many queries will be executed

        select * from categories;   => 1
        for each category => select * from products where category_id = ?;  => N

        N + 1 queries
         */

        for (Category category : categories) {
            for (Product product : category.getProducts()) {
                System.out.println(product.getName());
            }
        }
    }


    @Test
    @Transactional
    public void testFetchTypes() {
        /*
        1. LAZY
        2. EAGER
         */

        Optional<Category> categoryOpt = categoryRepository.findById(1L);

        if (categoryOpt.isPresent()) {
            Category category = categoryOpt.get();
            System.out.println();

            for (Product product : category.getProducts()) {
                System.out.println(product.getName());
            }
        }
    }

}