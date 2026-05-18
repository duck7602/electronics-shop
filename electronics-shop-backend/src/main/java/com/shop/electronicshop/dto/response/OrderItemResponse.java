package com.shop.electronicshop.dto.response;

import com.shop.electronicshop.entity.OrderItem;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderItemResponse {
    private Integer id;
    private Integer productId;
    private String imageUrl;
    private String productName;
    private Integer quantity;
    private Long price;

    public OrderItemResponse(OrderItem orderItem) {
        this.id = orderItem.getId();
        this.productId = orderItem.getProduct().getId();
        this.imageUrl = orderItem.getProduct().getImageUrl();
        this.productName = orderItem.getProduct().getName();
        this.quantity = orderItem.getQuantity();
        this.price = orderItem.getPrice();
    }
}
