        package com.tms.ecommerce.service;

        import com.tms.ecommerce.dto.ProductRequest;
        import com.tms.ecommerce.dto.ProductResponse;
        import java.util.Optional;
        import org.springframework.data.domain.Page;
        import org.springframework.data.domain.Pageable;

        public interface ProductService {
            Page<ProductResponse> getAllProducts(Pageable pageable);
            Optional<ProductResponse> getProductById(Long id);
            ProductResponse addProduct(ProductRequest productRequest);
            ProductResponse updateProduct(Long id, ProductRequest productRequest);
            void deactivateProduct(Long id);
            void deleteProduct(Long id);
            void reduceStock(Long productId, int quantity);
            void restoreStock(Long productId, int quantity);
            Page<ProductResponse> searchProducts(String name, String category, Double minPrice, Double maxPrice, int page, int size, String sortBy, String sortDir);
        }
