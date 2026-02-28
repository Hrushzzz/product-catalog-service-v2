package dev.hrushikesh.product_catalog_service_v2.controllers;

import dev.hrushikesh.product_catalog_service_v2.dtos.SearchRequestDTO;
import dev.hrushikesh.product_catalog_service_v2.models.Product;
import dev.hrushikesh.product_catalog_service_v2.services.ISearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/search")
public class SearchController {
    /*
    /search

    type: POST
     we have lot of things to pass in the request

     DTO

     */

    @Autowired
    private ISearchService searchService;

    @PostMapping
    public Page<Product> search(@RequestBody SearchRequestDTO searchRequestDTO) {
        Page<Product> products = searchService.searchProducts(
                searchRequestDTO.getQuery(),
                searchRequestDTO.getPageNo(),
                searchRequestDTO.getPageSize(),
                searchRequestDTO.getSortParams());

        return products;
    }
}
