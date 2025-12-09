package com.tms.ecommerce.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductResponse {
    private Long id;
    private String productUuid;
    private String name;
    private String categoryName;
    private BigDecimal price;
    private Integer stockQuantity;
    private String description;
    private List<String> imageUrls;
    private String weight;
    private String size;
    private String color;
    private boolean active;
    private boolean lowStock;
    // Lombok @Data generates getters/setters
}
