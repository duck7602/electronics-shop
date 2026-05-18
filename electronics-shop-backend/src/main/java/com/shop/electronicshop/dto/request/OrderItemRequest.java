package com.shop.electronicshop.dto.request;

import com.shop.electronicshop.entity.Order;
import com.shop.electronicshop.entity.OrderItem;
import com.shop.electronicshop.entity.Product;
import lombok.Data;

@Data
public class OrderItemRequest {
    private Integer productId;
    private Integer price;
    private Integer quantity;

    public OrderItem asOrderItem(Order order, Product product, Integer quantity) {
        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(order);
        orderItem.setProduct(product);
        orderItem.setQuantity(quantity);
        orderItem.setPrice(product.getPrice());
        return orderItem;
    }
}
