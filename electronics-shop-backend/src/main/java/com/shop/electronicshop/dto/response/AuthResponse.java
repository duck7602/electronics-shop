package com.shop.electronicshop.dto.response;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String username;
    private String tokenType = "Bearer ";
    private boolean isAdmin;//isAdmin true -> chuyển qua giao diện admin, false -> giao diện mua hàng
}
