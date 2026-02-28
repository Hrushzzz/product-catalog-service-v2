package dev.hrushikesh.product_catalog_service_v2.services;

import dev.hrushikesh.product_catalog_service_v2.dtos.SortParam;
import dev.hrushikesh.product_catalog_service_v2.models.Product;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ISearchService {
    Page<Product> searchProducts(String query,
                                 Integer pageNo,
                                 Integer pageSize,
                                 List<SortParam> sortParams);
}
