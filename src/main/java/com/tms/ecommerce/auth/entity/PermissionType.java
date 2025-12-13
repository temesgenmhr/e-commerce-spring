package com.tms.ecommerce.auth.entity;

/**
 * Enum representing all available permissions in the system
 */
public enum PermissionType {
    // Product Management
    PRODUCT_CREATE,
    PRODUCT_READ,
    PRODUCT_UPDATE,
    PRODUCT_DELETE,

    // Category Management
    CATEGORY_CREATE,
    CATEGORY_READ,
    CATEGORY_UPDATE,
    CATEGORY_DELETE,

    // Order Management
    ORDER_CREATE,
    ORDER_READ,
    ORDER_UPDATE,
    ORDER_DELETE,
    ORDER_STATUS_UPDATE,

    // User Management
    USER_CREATE,
    USER_READ,
    USER_UPDATE,
    USER_DELETE,
    USER_ROLE_ASSIGN,

    // Cart & Wishlist
    CART_MANAGE,
    WISHLIST_MANAGE,

    // Payment & Checkout
    PAYMENT_PROCESS,
    CHECKOUT_COMPLETE,

    // Role & Permission Management
    ROLE_CREATE,
    ROLE_READ,
    ROLE_UPDATE,
    ROLE_DELETE,
    PERMISSION_READ
}
