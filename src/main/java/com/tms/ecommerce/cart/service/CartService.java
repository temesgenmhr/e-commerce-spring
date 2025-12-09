package com.tms.ecommerce.cart.service;

import com.tms.ecommerce.cart.dto.*;
import com.tms.ecommerce.cart.entity.Cart;
import com.tms.ecommerce.auth.entity.User;

public interface CartService {
    CartDTO getCartByUser(User user);
    CartDTO addItemToCart(User user, AddCartItemRequest request);
    CartDTO updateCartItem(User user, UpdateCartItemRequest request);
    CartDTO removeCartItem(User user, RemoveCartItemRequest request);
    void clearCart(User user);
}
