        package com.tms.ecommerce.product;

        import java.io.IOException;
import java.util.Optional;
        import org.springframework.data.domain.Page;
        import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import com.tms.ecommerce.product.dto.ProductRequest;
import com.tms.ecommerce.product.dto.ProductResponse;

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
            String uploadProductImage(MultipartFile file) throws IOException;
        }
