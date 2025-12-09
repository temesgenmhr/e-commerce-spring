package com.tms.ecommerce.wishlist;

import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.product.Product;
import com.tms.ecommerce.product.ProductRepository;
import com.tms.ecommerce.wishlist.dto.*;
import com.tms.ecommerce.wishlist.entity.Wishlist;
import com.tms.ecommerce.wishlist.entity.WishlistItem;
import com.tms.ecommerce.wishlist.repository.WishlistRepository;
import com.tms.ecommerce.wishlist.repository.WishlistItemRepository;
import com.tms.ecommerce.wishlist.service.WishlistServiceImpl;
import com.tms.ecommerce.cart.service.CartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class WishlistServiceImplTest {
    @Mock
    private WishlistRepository wishlistRepository;
    @Mock
    private WishlistItemRepository wishlistItemRepository;
    @Mock
    private ProductRepository productRepository;
    @Mock
    private CartService cartService;

    @InjectMocks
    private WishlistServiceImpl wishlistService;

    private User user;
    private Product product;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId("user-1");
        product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        product.setStockQuantity(10);
    }

    @Test
    void testAddItemToWishlist_Success() {
        Wishlist wishlist = new Wishlist();
        wishlist.setId(1L);
        wishlist.setUser(user);
        wishlist.setItems(new ArrayList<>());
        when(wishlistRepository.findByUser(user)).thenReturn(Optional.of(wishlist));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        AddWishlistItemRequest request = new AddWishlistItemRequest();
        request.setProductId(1L);
        WishlistDTO result = wishlistService.addItemToWishlist(user, request);
        assertEquals(1, result.getItems().size());
    }

    @Test
    void testRemoveItemFromWishlist_Success() {
        Wishlist wishlist = new Wishlist();
        wishlist.setId(1L);
        wishlist.setUser(user);
        WishlistItem item = new WishlistItem();
        item.setId(10L);
        item.setWishlist(wishlist);
        item.setProduct(product);
        wishlist.setItems(new ArrayList<>());
        wishlist.getItems().add(item);
        when(wishlistRepository.findByUser(user)).thenReturn(Optional.of(wishlist));
        when(wishlistItemRepository.findById(10L)).thenReturn(Optional.of(item));
        RemoveWishlistItemRequest request = new RemoveWishlistItemRequest();
        request.setWishlistItemId(10L);
        WishlistDTO result = wishlistService.removeItemFromWishlist(user, request);
        assertTrue(result.getItems().isEmpty());
    }

    @Test
    void testMoveItemToCart_Success() {
        Wishlist wishlist = new Wishlist();
        wishlist.setId(1L);
        wishlist.setUser(user);
        WishlistItem item = new WishlistItem();
        item.setId(10L);
        item.setWishlist(wishlist);
        item.setProduct(product);
        wishlist.setItems(new ArrayList<>());
        wishlist.getItems().add(item);
        when(wishlistRepository.findByUser(user)).thenReturn(Optional.of(wishlist));
        when(wishlistItemRepository.findById(10L)).thenReturn(Optional.of(item));
        RemoveWishlistItemRequest request = new RemoveWishlistItemRequest();
        request.setWishlistItemId(10L);
        WishlistDTO result = wishlistService.moveItemToCart(user, request);
        assertTrue(result.getItems().isEmpty());
    }

    @Test
    void testClearWishlist_Success() {
        Wishlist wishlist = new Wishlist();
        wishlist.setId(1L);
        wishlist.setUser(user);
        WishlistItem item1 = new WishlistItem();
        item1.setId(10L);
        item1.setWishlist(wishlist);
        item1.setProduct(product);
        WishlistItem item2 = new WishlistItem();
        item2.setId(11L);
        item2.setWishlist(wishlist);
        item2.setProduct(product);
        wishlist.setItems(new ArrayList<>());
        wishlist.getItems().add(item1);
        wishlist.getItems().add(item2);
        when(wishlistRepository.findByUser(user)).thenReturn(Optional.of(wishlist));
        wishlistService.clearWishlist(user);
        assertTrue(wishlist.getItems().isEmpty());
    }
}
