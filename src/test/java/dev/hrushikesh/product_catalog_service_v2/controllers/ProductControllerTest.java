package dev.hrushikesh.product_catalog_service_v2.controllers;

import dev.hrushikesh.product_catalog_service_v2.dtos.ProductDTO;
import dev.hrushikesh.product_catalog_service_v2.models.Product;
import dev.hrushikesh.product_catalog_service_v2.services.StorageProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
class ProductControllerTest {

    @Autowired
    private ProductController productController;

    @MockitoBean
    private StorageProductService storageProductService;
    private Exception exception;

    /*
    Happy scenario for getProductById :::
    Arrange, Act and Assert

    We are  creating a product and add a condition that when
    productService.getProductById is called with the id
    which we pass in the product controller method
    then it has to return this newly created product.
     */

    @Test
    public void testGetProductById_WithValidId_RunSuccessfully() {
        // ARRANGE ::
        Product product = new Product();
        product.setId(1L);
        product.setName("iPhone 17 ProMax");
        product.setDescription("This is the newly launched Phone");
        product.setPrice(999.9);

        when(storageProductService.getProductById(1L)).thenReturn(product);

        // ACT ::
        ResponseEntity<ProductDTO> productDTOResponseEntity = productController.getProductById(1L);

        // ASSERT ::
        assertNotNull(productDTOResponseEntity);
        assertNotNull(productDTOResponseEntity.getBody());
        assertEquals(product.getId(), productDTOResponseEntity.getBody().getId());
        assertEquals(product.getName(), productDTOResponseEntity.getBody().getName());
        assertEquals(product.getDescription(), productDTOResponseEntity.getBody().getDescription());

        verify(storageProductService, times(1)).getProductById(1L);
         /*
        The verify() method is used in Mockito to check whether a mocked method was called,
        how many times, and with what arguments during a test.
         */
    }


    /*
    Sad scenario ::

    assertThrows(ExpectedException.class, () -> {
        // code that should throw the exception
    });
     */

    @Test
    public void testGetProductById_WithNegativeId_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> {
            productController.getProductById(-1L);
        });

        verify(storageProductService, times(0)).
                getProductById(-1L);

        Exception exception = assertThrows(IllegalArgumentException.class, () ->
            productController.getProductById(-1L)
        );

        assertEquals("Product ID must be greater than 0", exception.getMessage());
        //productController.getProductById(-1L); //get an exception
    }
}

/*
MockMVC tests are a way to test your Spring MVC controllers without starting the full server.

They simulate HTTP requests (GET, POST, PUT…) and let you test:
- Controller endpoints
- Request validation
- Request/response structure
- HTTP status codes
- JSON serialization/deserialization
- Interactions with services (via mocks)

They are fast, lightweight, and focused.
 */