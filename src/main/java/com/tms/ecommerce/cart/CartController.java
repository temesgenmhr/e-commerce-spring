package com.tms.ecommerce.cart;

import com.tms.ecommerce.auth.entity.User;
import org.springframework.security.core.Authentication;
import com.tms.ecommerce.cart.dto.*;
import com.tms.ecommerce.cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @PreAuthorize("hasAuthority('CART_MANAGE')")
    @GetMapping
    public ResponseEntity<CartDTO> getCart(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(cartService.getCartByUser(user));
    }

    @PreAuthorize("hasAuthority('CART_MANAGE')")
    @PostMapping("/add")
    public ResponseEntity<CartDTO> addItem(Authentication authentication,
            @RequestBody AddCartItemRequest request) {
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(cartService.addItemToCart(user, request));
    }

    @PreAuthorize("hasAuthority('CART_MANAGE')")
    @PutMapping("/update")
    public ResponseEntity<CartDTO> updateItem(Authentication authentication,
            @RequestBody UpdateCartItemRequest request) {
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(cartService.updateCartItem(user, request));
    }

    @PreAuthorize("hasAuthority('CART_MANAGE')")
    @DeleteMapping("/remove")
    public ResponseEntity<CartDTO> removeItem(Authentication authentication,
            @RequestBody RemoveCartItemRequest request) {
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(cartService.removeCartItem(user, request));
    }

    @PreAuthorize("hasAuthority('CART_MANAGE')")
    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearCart(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        cartService.clearCart(user);
        return ResponseEntity.noContent().build();
    }
}
