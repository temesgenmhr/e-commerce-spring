package com.tms.ecommerce.wishlist.service;

import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.product.Product;
import com.tms.ecommerce.product.ProductRepository;
import com.tms.ecommerce.wishlist.dto.*;
import com.tms.ecommerce.wishlist.entity.Wishlist;
import com.tms.ecommerce.wishlist.entity.WishlistItem;
import com.tms.ecommerce.wishlist.repository.WishlistRepository;
import com.tms.ecommerce.wishlist.repository.WishlistItemRepository;
import com.tms.ecommerce.cart.service.CartService;
import com.tms.ecommerce.cart.dto.AddCartItemRequest;
import com.tms.ecommerce.exception.ProductNotFoundException;
import com.tms.ecommerce.exception.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class WishlistServiceImpl implements WishlistService {
    @Autowired
    private WishlistRepository wishlistRepository;
    @Autowired
    private WishlistItemRepository wishlistItemRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CartService cartService;

    @Override
    public WishlistDTO getWishlistByUser(User user) {
        Wishlist wishlist = wishlistRepository.findByUser(user).orElseGet(() -> createWishlist(user));
        return toWishlistDTO(wishlist);
    }

    @Override
    @Transactional
    public WishlistDTO addItemToWishlist(User user, AddWishlistItemRequest request) {
        Wishlist wishlist = wishlistRepository.findByUser(user).orElseGet(() -> createWishlist(user));
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));
        Optional<WishlistItem> existingItem = wishlist.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst();
        if (existingItem.isPresent()) {
            throw new ValidationException("Product already in wishlist");
        }
        WishlistItem item = new WishlistItem();
        item.setWishlist(wishlist);
        item.setProduct(product);
        wishlist.getItems().add(item);
        wishlistItemRepository.save(item);
        wishlistRepository.save(wishlist);
        return toWishlistDTO(wishlist);
    }

    @Override
    @Transactional
    public WishlistDTO removeItemFromWishlist(User user, RemoveWishlistItemRequest request) {
        Wishlist wishlist = wishlistRepository.findByUser(user).orElseThrow(() -> new ValidationException("Wishlist not found"));
        WishlistItem item = wishlistItemRepository.findById(request.getWishlistItemId())
                .orElseThrow(() -> new ValidationException("Wishlist item not found"));
        if (item.getWishlist().getId().equals(wishlist.getId())) {
            wishlist.getItems().remove(item);
            wishlistItemRepository.delete(item);
        }
        return toWishlistDTO(wishlist);
    }

    @Override
    @Transactional
    public WishlistDTO moveItemToCart(User user, RemoveWishlistItemRequest request) {
        Wishlist wishlist = wishlistRepository.findByUser(user).orElseThrow(() -> new ValidationException("Wishlist not found"));
        WishlistItem item = wishlistItemRepository.findById(request.getWishlistItemId())
                .orElseThrow(() -> new ValidationException("Wishlist item not found"));
        if (item.getWishlist().getId().equals(wishlist.getId())) {
            // Add to cart
            AddCartItemRequest cartRequest = new AddCartItemRequest();
            cartRequest.setProductId(item.getProduct().getId());
            cartRequest.setQuantity(1);
            cartService.addItemToCart(user, cartRequest);
            // Remove from wishlist
            wishlist.getItems().remove(item);
            wishlistItemRepository.delete(item);
        }
        return toWishlistDTO(wishlist);
    }

    @Override
    @Transactional
    public void clearWishlist(User user) {
        Wishlist wishlist = wishlistRepository.findByUser(user).orElseThrow(() -> new ValidationException("Wishlist not found"));
        for (WishlistItem item : new ArrayList<>(wishlist.getItems())) {
            wishlist.getItems().remove(item);
            wishlistItemRepository.delete(item);
        }
        wishlistRepository.save(wishlist);
    }

    private Wishlist createWishlist(User user) {
        Wishlist wishlist = new Wishlist();
        wishlist.setUser(user);
        wishlist.setItems(new ArrayList<>());
        return wishlistRepository.save(wishlist);
    }

    private WishlistDTO toWishlistDTO(Wishlist wishlist) {
        WishlistDTO dto = new WishlistDTO();
        dto.setId(wishlist.getId());
        dto.setUserId(wishlist.getUser().getId());
        List<WishlistItemDTO> itemDTOs = new ArrayList<>();
        for (WishlistItem item : wishlist.getItems()) {
            WishlistItemDTO itemDTO = new WishlistItemDTO();
            itemDTO.setId(item.getId());
            itemDTO.setProductId(item.getProduct().getId());
            itemDTO.setProductName(item.getProduct().getName());
            itemDTO.setOutOfStock(item.getProduct().getStockQuantity() == 0);
            itemDTOs.add(itemDTO);
        }
        dto.setItems(itemDTOs);
        return dto;
    }
}
