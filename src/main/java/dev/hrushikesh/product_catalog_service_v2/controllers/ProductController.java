package dev.hrushikesh.product_catalog_service_v2.controllers;

import dev.hrushikesh.product_catalog_service_v2.dtos.ProductDTO;
import dev.hrushikesh.product_catalog_service_v2.models.Product;
import dev.hrushikesh.product_catalog_service_v2.services.IProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {

    IProductService productService;

    /*
    Constructor Injection
    */
    public ProductController(@Qualifier("storageProductService") IProductService productService) {
        this.productService = productService;
    }

    // getProductById API ::
    @GetMapping("/products/{id}")
    ResponseEntity<ProductDTO> getProductById(@PathVariable("id") Long id) {
        if (id < 1) {
            throw new IllegalArgumentException("Id must be greater than 0");
        }

        Product product = productService.getProductById(id);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        ProductDTO productDTO = product.convertToProductDTO(product);
        return new ResponseEntity<>(productDTO, HttpStatus.OK);
    }

    // getAllProducts API ::
    @GetMapping("/products")
    List<ProductDTO> getAllProducts() {
        List<ProductDTO> productDTOS = new ArrayList<>();
        // calling Service Layer to get all products
        List<Product> products = productService.getAllProducts();
        if (products != null) {
            for (Product product : products) {
                productDTOS.add(product.convertToProductDTO(product));
            }
        }
        return productDTOS;
    }

    // createProduct API ::
    @PostMapping("/products")
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productDTO) {
        Product product = productDTO.convertToProduct();
        Product savedProduct = productService.createProduct(product);

        if (savedProduct == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

        ProductDTO responseDTO = savedProduct.convertToProductDTO(savedProduct);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    // updateProduct API ::
    @PutMapping("/products/{id}")
    ProductDTO updateProduct(@PathVariable("id") Long productId, @RequestBody ProductDTO productDTO) {
        if (productId < 1) {
            throw new IllegalArgumentException("Id must be greater than 0");
        }
        Product  product = productDTO.convertToProduct();
        if (product != null) {
            return product.convertToProductDTO(product);
        }
        return null;
    }

    @GetMapping("/products/{productId}/{userId}")
    public ProductDTO getProductDetailsBasedOnUserRole(@PathVariable Long productId, @PathVariable Long userId) {
        System.out.println("Call reaching this api");
        Product product = productService.getProductBasedOnUserScope(productId, userId);
        return null;
    }

     /*
    Test in isolation
    a() {
        b(); //we need mock of b
    }
     */
}

/*
path variable /id/
request body { "" : "" }
Query params ?category=electronics


2 ways to solve ambiguity ::
1. Primary implementation
2. Qualifier
 */

