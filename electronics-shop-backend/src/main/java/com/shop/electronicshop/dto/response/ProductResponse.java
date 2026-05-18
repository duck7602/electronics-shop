package com.shop.electronicshop.dto.response;

import com.shop.electronicshop.entity.Product;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

@Data
public class ProductResponse {
    private Integer id;
    private String imageUrl;
    private String name;
    private String description;
    private Long price;
    private Integer quantity;
    private Integer categoryID;
    private String categoryName;//category + Name
    private Integer brandID;
    private String brandName;//

    public ProductResponse(Product product) {
        this.id = product.getId();
        this.imageUrl = product.getImageUrl();
        this.name = product.getName();
        this.description = product.getDescription();
        this.price = product.getPrice();
        this.quantity = product.getQuantity();
        this.categoryID = Objects.nonNull(product.getCategory()) ? product.getCategory().getId() : null;
        this.categoryName = Objects.nonNull(product.getCategory()) ? product.getCategory().getName() : StringUtils.EMPTY;
        this.brandID = Objects.nonNull(product.getBrand()) ? product.getBrand().getId() : null;
        this.brandName = Objects.nonNull(product.getBrand()) ? product.getBrand().getName() : StringUtils.EMPTY;
    }
}
