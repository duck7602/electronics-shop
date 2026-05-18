package com.shop.electronicshop.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class PreProductResponse {
    private List<CategoryResponse> categories;
    private List<BrandResponse> brands;

    public PreProductResponse() {
    }

    public PreProductResponse(List<CategoryResponse> categories, List<BrandResponse> brands) {
        this.categories = categories;
        this.brands = brands;
    }
}
