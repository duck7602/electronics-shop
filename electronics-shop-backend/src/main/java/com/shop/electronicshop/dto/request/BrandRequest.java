package com.shop.electronicshop.dto.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class BrandRequest {
    private Integer id;
    private String code;
    @NotEmpty(message = "Phải nhập tên")
    private String name;
    private String description;
}
