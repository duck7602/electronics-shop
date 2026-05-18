package com.shop.electronicshop.service;

import com.shop.electronicshop.dto.request.OrderRequest;
import com.shop.electronicshop.dto.response.OrderDetailResponse;
import com.shop.electronicshop.dto.response.OrderResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IOrderService {
    void createOrder(OrderRequest request);

    List<OrderResponse> getAllOrdersByUser(String status);

    void changeStatus(Integer id, String status);

    OrderDetailResponse getOrderDetail(Integer id);

    Page<OrderResponse> getAllOrdersByAdmin(int page, String fullName, String username, String phone, String status, String orderDateStart, String orderDateEnd);

    void changeStatusInAdmin(Integer id, String status);

    List<OrderResponse> revenue(String from, String to);
}
