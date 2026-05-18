package com.shop.electronicshop.service;

import com.shop.electronicshop.dto.request.BrandRequest;
import com.shop.electronicshop.dto.response.BrandResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

public interface IBrandService {
    Page<BrandResponse> load(int page, String name, String description);

    void deleteById(Integer id);

    void createOrUpdate(BrandRequest request, MultipartFile file);

    BrandResponse findByID(int id);
}
