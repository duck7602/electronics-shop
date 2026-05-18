package com.shop.electronicshop.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class HomeResponse {
    private List<ProductResponse> products;
    private List<CategoryResponse> categories;
    private List<BrandResponse> brands;

    public HomeResponse(List<ProductResponse> products, List<CategoryResponse> categories, List<BrandResponse> brands) {
        this.products = products;
        this.categories = categories;
        this.brands = brands;
    }
}
