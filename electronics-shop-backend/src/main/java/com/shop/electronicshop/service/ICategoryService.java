package com.shop.electronicshop.service;

import com.shop.electronicshop.dto.request.CategoryRequest;
import com.shop.electronicshop.dto.response.CategoryResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

public interface ICategoryService {
    Page<CategoryResponse> load(int page, String name, String description);

    void deleteById(Integer id);

    void createOrUpdate(@Valid CategoryRequest request);

    CategoryResponse findByID(int id);
}
