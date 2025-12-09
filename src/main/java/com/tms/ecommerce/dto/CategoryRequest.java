package com.tms.ecommerce.dto;

import lombok.Data;

@Data
public class CategoryRequest {
    private String name;
    private Long parentId;
    // Lombok @Data generates getters/setters
}
