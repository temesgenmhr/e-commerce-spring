package com.tms.ecommerce.product;

import com.tms.ecommerce.product.dto.ProductRequest;
import com.tms.ecommerce.product.dto.ProductResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.Arrays;
import java.util.Optional;
import java.util.List;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ProductServiceImplTest {
    @Mock
    private ProductRepository productRepository;
    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        product = Product.builder().id(1L).name("Laptop").price(BigDecimal.valueOf(1000.0)).build();
    }

    @Test
    void testAddProduct() {
        ProductRequest request = ProductRequest.builder().name("Laptop").price(BigDecimal.valueOf(1000.0)).categoryId(1L).stockQuantity(10).description("desc").imageUrl("img.jpg").build();
        when(productRepository.save(any(Product.class))).thenReturn(product);
        ProductResponse response = productService.addProduct(request);
        assertNotNull(response);
        assertEquals("Laptop", response.getName());
    }

    @Test
    void testGetProductById_Found() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        Optional<ProductResponse> response = productService.getProductById(1L);
        assertTrue(response.isPresent());
        assertEquals(1L, response.get().getId());
    }

    @Test
    void testGetProductById_NotFound() {
        when(productRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(com.tms.ecommerce.exception.ProductNotFoundException.class, () -> productService.getProductById(2L));
    }

    @Test
    void testGetAllProducts() {
        Pageable pageable = mock(Pageable.class);
        Page<Product> productPage = new PageImpl<>(Arrays.asList(product));
        when(productRepository.findAll(pageable)).thenReturn(productPage);
        Page<ProductResponse> responses = productService.getAllProducts(pageable);
        assertNotNull(responses);
        assertEquals(1, responses.getContent().size());
        assertEquals("Laptop", responses.getContent().get(0).getName());
    }

    @Test
    void testUpdateProduct() {
        ProductRequest request = ProductRequest.builder().name("Tablet").price(BigDecimal.valueOf(500.0)).categoryId(1L).stockQuantity(5).description("desc").imageUrl("img.jpg").build();
        Product updated = Product.builder().id(1L).name("Tablet").price(BigDecimal.valueOf(500.0)).build();
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenReturn(updated);
        ProductResponse response = productService.updateProduct(1L, request);
        assertNotNull(response);
        assertEquals("Tablet", response.getName());
    }

    @Test
    void testDeleteProduct() {
        doNothing().when(productRepository).deleteById(1L);
        assertDoesNotThrow(() -> productService.deleteProduct(1L));
    }
}
