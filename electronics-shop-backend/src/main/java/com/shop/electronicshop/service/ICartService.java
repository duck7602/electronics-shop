package com.shop.electronicshop.service;

import com.shop.electronicshop.dto.request.CartRequest;
import com.shop.electronicshop.dto.response.CartResponse;

public interface ICartService {
    CartResponse getCart();

    void updateCartItem(CartRequest request);
}
