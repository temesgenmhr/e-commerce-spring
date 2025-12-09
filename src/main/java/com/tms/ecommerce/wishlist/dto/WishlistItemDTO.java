
package com.tms.ecommerce.wishlist.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WishlistItemDTO {
    private Long id;
    private Long productId;
    private String productName;
    private boolean outOfStock;
}
