package dev.hrushikesh.product_catalog_service_v2.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class SearchRequestDTO {
    private String query;
    private Integer pageNo;
    private Integer pageSize;
    private List<SortParam> sortParams;
    /*
    Sort by this field, asc, desc
     */
}

/*
Fuzzy search

good morning
gd mrng
good mornng
gm

Transformers architecture
Google Bert
 */