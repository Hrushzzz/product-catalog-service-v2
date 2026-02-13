package dev.hrushikesh.product_catalog_service_v2.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    @Transactional
    public void testJPAMethods() {
        String description = productRepository.findDescriptionWhereIdIs(4L);
        assertEquals("electronics", description);
    }
}