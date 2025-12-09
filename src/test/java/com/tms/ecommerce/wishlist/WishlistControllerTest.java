package com.tms.ecommerce.wishlist;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tms.ecommerce.auth.entity.User;
import com.tms.ecommerce.wishlist.dto.*;
import com.tms.ecommerce.wishlist.service.WishlistService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class WishlistControllerTest {

    private MockMvc mockMvc;

    @Mock
    private WishlistService wishlistService;

    @InjectMocks
    private WishlistController wishlistController;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(wishlistController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testGetWishlist() throws Exception {
        User user = new User();
        user.setId("user-1");
        WishlistDTO wishlistDTO = new WishlistDTO();
        wishlistDTO.setId(1L);
        wishlistDTO.setUserId("user-1");
        wishlistDTO.setItems(Collections.emptyList());
        Authentication authentication = org.mockito.Mockito.mock(Authentication.class);
        when(authentication.getPrincipal()).thenReturn(user);
        when(wishlistService.getWishlistByUser(any(User.class))).thenReturn(wishlistDTO);
        mockMvc.perform(get("/api/v1/wishlist").principal(authentication))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void testAddItem() throws Exception {
        User user = new User();
        user.setId("user-1");
        AddWishlistItemRequest request = new AddWishlistItemRequest();
        request.setProductId(1L);
        WishlistDTO wishlistDTO = new WishlistDTO();
        wishlistDTO.setId(1L);
        Authentication authentication = org.mockito.Mockito.mock(Authentication.class);
        when(authentication.getPrincipal()).thenReturn(user);
        when(wishlistService.addItemToWishlist(any(User.class), any(AddWishlistItemRequest.class))).thenReturn(wishlistDTO);
        mockMvc.perform(post("/api/v1/wishlist/add")
                .principal(authentication)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void testRemoveItem() throws Exception {
        User user = new User();
        user.setId("user-1");
        RemoveWishlistItemRequest request = new RemoveWishlistItemRequest();
        request.setWishlistItemId(10L);
        WishlistDTO wishlistDTO = new WishlistDTO();
        wishlistDTO.setId(1L);
        Authentication authentication = org.mockito.Mockito.mock(Authentication.class);
        when(authentication.getPrincipal()).thenReturn(user);
        when(wishlistService.removeItemFromWishlist(any(User.class), any(RemoveWishlistItemRequest.class))).thenReturn(wishlistDTO);
        mockMvc.perform(delete("/api/v1/wishlist/remove")
                .principal(authentication)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void testMoveToCart() throws Exception {
        User user = new User();
        user.setId("user-1");
        RemoveWishlistItemRequest request = new RemoveWishlistItemRequest();
        request.setWishlistItemId(10L);
        WishlistDTO wishlistDTO = new WishlistDTO();
        wishlistDTO.setId(1L);
        Authentication authentication = org.mockito.Mockito.mock(Authentication.class);
        when(authentication.getPrincipal()).thenReturn(user);
        when(wishlistService.moveItemToCart(any(User.class), any(RemoveWishlistItemRequest.class))).thenReturn(wishlistDTO);
        mockMvc.perform(post("/api/v1/wishlist/move-to-cart")
                .principal(authentication)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void testClearWishlist() throws Exception {
        User user = new User();
        user.setId("user-1");
        Authentication authentication = org.mockito.Mockito.mock(Authentication.class);
        when(authentication.getPrincipal()).thenReturn(user);
        mockMvc.perform(delete("/api/v1/wishlist/clear")
                .principal(authentication))
                .andExpect(status().isNoContent());
    }
}
