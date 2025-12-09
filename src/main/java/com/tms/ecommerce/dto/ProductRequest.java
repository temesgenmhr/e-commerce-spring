package com.tms.ecommerce.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductRequest {
    private String name;
    private Long categoryId;
    private BigDecimal price;
    private Integer stockQuantity;
    private String description;
    private List<String> imageUrls;
    private String weight;
    private String size;
    private String color;
    // Lombok @Data generates getters/setters
}
