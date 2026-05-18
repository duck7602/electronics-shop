package com.shop.electronicshop.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class ProductDetailResponse {
    private ProductResponse product;
    private List<ProductResponse> products;

    public ProductDetailResponse(ProductResponse product, List<ProductResponse> products) {
        this.product = product;
        this.products = products;
    }

}
