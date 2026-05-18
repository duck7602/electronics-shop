package com.shop.electronicshop.service;

import com.shop.electronicshop.dto.request.AuthRequest;
import com.shop.electronicshop.dto.request.ChangePasswordRequest;
import com.shop.electronicshop.dto.request.RegisterUserRequest;
import com.shop.electronicshop.dto.response.AuthResponse;
import com.shop.electronicshop.dto.response.UserResponse;
import org.springframework.data.domain.Page;

public interface IUserService {
    Page<UserResponse> findAll(int page, String username, String fullname, String email, String phone);

    void changeStatus(Integer id);

    AuthResponse login(AuthRequest request, boolean isAdmin);

    void register(RegisterUserRequest request);

    void changePassword(ChangePasswordRequest request);
    void forgetPassword(RegisterUserRequest request);
}
