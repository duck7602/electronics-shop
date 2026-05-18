package com.shop.electronicshop.dto.response;

import com.shop.electronicshop.entity.Order;
import com.shop.electronicshop.utils.DateUtils;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class OrderDetailResponse {
    private Integer orderId;
    private String username;
    private String fullName;
    private String createdDate;
    private List<OrderItemResponse> orderItemResponses;
    private Long totalPrice;

    public OrderDetailResponse(Order order, List<OrderItemResponse> orderItemResponses) {
        this.orderId = order.getId();
        this.orderItemResponses = orderItemResponses;
        this.totalPrice = order.getTotalPrice();
        this.username = order.getUser().getUsername();
        this.fullName = order.getFullName();
        this.createdDate = DateUtils.toDateTime(order.getCreated());
    }
}
