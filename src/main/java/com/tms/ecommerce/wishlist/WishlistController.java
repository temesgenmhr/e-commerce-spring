package com.tms.ecommerce.wishlist;

import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.wishlist.dto.*;
import com.tms.ecommerce.wishlist.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/wishlist")
public class WishlistController {
    @Autowired
    private WishlistService wishlistService;

    @PreAuthorize("hasAuthority('WISHLIST_MANAGE')")
    @GetMapping
    public ResponseEntity<WishlistDTO> getWishlist(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(wishlistService.getWishlistByUser(user));
    }

    @PreAuthorize("hasAuthority('WISHLIST_MANAGE')")
    @PostMapping("/add")
    public ResponseEntity<WishlistDTO> addItem(Authentication authentication,
            @RequestBody AddWishlistItemRequest request) {
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(wishlistService.addItemToWishlist(user, request));
    }

    @PreAuthorize("hasAuthority('WISHLIST_MANAGE')")
    @DeleteMapping("/remove")
    public ResponseEntity<WishlistDTO> removeItem(Authentication authentication,
            @RequestBody RemoveWishlistItemRequest request) {
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(wishlistService.removeItemFromWishlist(user, request));
    }

    @PreAuthorize("hasAuthority('WISHLIST_MANAGE')")
    @PostMapping("/move-to-cart")
    public ResponseEntity<WishlistDTO> moveToCart(Authentication authentication,
            @RequestBody RemoveWishlistItemRequest request) {
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(wishlistService.moveItemToCart(user, request));
    }

    @PreAuthorize("hasAuthority('WISHLIST_MANAGE')")
    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearWishlist(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        wishlistService.clearWishlist(user);
        return ResponseEntity.noContent().build();
    }
}
