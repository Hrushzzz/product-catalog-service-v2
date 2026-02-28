package dev.hrushikesh.product_catalog_service_v2.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

/*
Within all results
sort by description, sort by price
electronics 300
electronics 250
 */

public class SortParam {
    private String paramName;
    private SortType order;
}
