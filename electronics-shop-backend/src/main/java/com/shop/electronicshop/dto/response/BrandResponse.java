package com.shop.electronicshop.dto.response;

import com.shop.electronicshop.entity.Brand;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Data
public class BrandResponse {
    private Integer id;
    private String imageUrl;
    private String name;
    private String code;
    private String description;

    public BrandResponse(Brand brand) {
        this.id = brand.getId();
        this.code = brand.getCode();
        this.imageUrl = StringUtils.isEmpty(brand.getImageUrl()) ? StringUtils.EMPTY : brand.getImageUrl();
        this.name = StringUtils.isEmpty(brand.getName()) ? StringUtils.EMPTY : brand.getName();
        this.description = StringUtils.isEmpty(brand.getDescription()) ? StringUtils.EMPTY : brand.getDescription();
    }
}
