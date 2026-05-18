package com.shop.electronicshop.dto.response;

import com.shop.electronicshop.entity.CartItem;
import com.shop.electronicshop.entity.User;
import lombok.Data;

import java.util.List;

@Data
public class CartResponse {
    private Integer id;
    private List<CartItemResponse> cartItemResponses;
    private Long totalPrice;
    private UserResponse userResponse;

    public CartResponse(Integer id, List<CartItem> cartItems, User user) {
        this.id = id;
        this.cartItemResponses = cartItems.stream().map(CartItemResponse::new).toList();
        this.totalPrice = cartItems.stream().mapToLong(item -> item.getProduct().getPrice() * item.getQuantity()).sum();
        this.userResponse = new  UserResponse(user);
    }
}
