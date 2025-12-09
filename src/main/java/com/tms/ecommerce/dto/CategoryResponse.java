package com.tms.ecommerce.dto;

import lombok.Data;

@Data
public class CategoryResponse {
    private Long id;
    private String name;
    private String parentName;
    // Lombok @Data generates getters/setters
}
