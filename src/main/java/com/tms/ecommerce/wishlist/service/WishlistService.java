package com.tms.ecommerce.wishlist.service;

import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.wishlist.dto.*;

public interface WishlistService {
    WishlistDTO getWishlistByUser(User user);
    WishlistDTO addItemToWishlist(User user, AddWishlistItemRequest request);
    WishlistDTO removeItemFromWishlist(User user, RemoveWishlistItemRequest request);
    WishlistDTO moveItemToCart(User user, RemoveWishlistItemRequest request);
    void clearWishlist(User user);
}
