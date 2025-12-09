package com.tms.ecommerce.product;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tms.ecommerce.product.dto.ProductRequest;
import com.tms.ecommerce.product.dto.ProductResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.Arrays;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {
    private MockMvc mockMvc;

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    private ObjectMapper objectMapper;
    private ProductResponse productResponse;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(productController).build();
        objectMapper = new ObjectMapper();
        productResponse = ProductResponse.builder().id(1L).name("Laptop").price(java.math.BigDecimal.valueOf(1000.0)).build();
    }

        @Test
        void testAddProduct() throws Exception {
        ProductRequest request = ProductRequest.builder()
            .name("Laptop")
            .price(java.math.BigDecimal.valueOf(1000.0))
            .categoryId(1L)
            .stockQuantity(10)
            .description("desc")
            .imageUrl("img.jpg")
            .build();
        when(productService.addProduct(any(ProductRequest.class))).thenReturn(productResponse);
        mockMvc.perform(post("/products")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Laptop"));
        }

    @Test
    void testGetProductById() throws Exception {
        when(productService.getProductById(1L)).thenReturn(java.util.Optional.of(productResponse));
        mockMvc.perform(get("/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void testGetAllProducts() throws Exception {
        Pageable pageable = Pageable.unpaged();
        Page<ProductResponse> page = new PageImpl<>(Arrays.asList(productResponse));
        when(productService.getAllProducts(any(Pageable.class))).thenReturn(page);
        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name").value("Laptop"));
    }

        @Test
        void testUpdateProduct() throws Exception {
        ProductRequest request = ProductRequest.builder()
            .name("Tablet")
            .price(java.math.BigDecimal.valueOf(500.0))
            .categoryId(1L)
            .stockQuantity(5)
            .description("desc")
            .imageUrl("img.jpg")
            .build();
        ProductResponse updated = ProductResponse.builder().id(1L).name("Tablet").price(java.math.BigDecimal.valueOf(500.0)).build();
        when(productService.updateProduct(eq(1L), any(ProductRequest.class))).thenReturn(updated);
        mockMvc.perform(put("/products/1")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Tablet"));
        }

    @Test
    void testDeleteProduct() throws Exception {
        doNothing().when(productService).deleteProduct(1L);
        mockMvc.perform(delete("/products/1"))
                .andExpect(status().isNoContent());
    }
}
