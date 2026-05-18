package com.shop.electronicshop.service;

import com.shop.electronicshop.dto.request.ProductRequest;
import com.shop.electronicshop.dto.response.PreProductResponse;
import com.shop.electronicshop.dto.response.ProductDetailResponse;
import com.shop.electronicshop.dto.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IProductService {
    Page<ProductResponse> findAll(int page, String name, Integer categoryId, Integer brandId);

    void deleteById(Integer id);

    ProductResponse findByID(int id);

    PreProductResponse initPre();

    void createOrUpdate(ProductRequest productRequest, MultipartFile file);

    ProductDetailResponse getProductDetail(int id);

    Page<ProductResponse> getProductsInShop(int page, String name, String categoryCode, List<String> brandCodes, Integer minPrice, Integer maxPrice);

    List<ProductResponse> lowStock();
}
