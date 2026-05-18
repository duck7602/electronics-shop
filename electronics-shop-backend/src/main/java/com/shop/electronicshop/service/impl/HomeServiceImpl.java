package com.shop.electronicshop.service.impl;

import com.shop.electronicshop.entity.DeletedStatus;
import com.shop.electronicshop.entity.FeaturedStatus;
import com.shop.electronicshop.repository.IBrandRepository;
import com.shop.electronicshop.repository.ICategoryRepository;
import com.shop.electronicshop.repository.IProductRepository;
import com.shop.electronicshop.dto.response.BrandResponse;
import com.shop.electronicshop.dto.response.CategoryResponse;
import com.shop.electronicshop.dto.response.HomeResponse;
import com.shop.electronicshop.dto.response.ProductResponse;
import com.shop.electronicshop.service.IHomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomeServiceImpl implements IHomeService {

    @Autowired
    private IProductRepository productRepository;

    @Autowired
    private IBrandRepository brandRepository;

    @Autowired
    private ICategoryRepository categoryRepository;

    @Override
    public HomeResponse home() {
        List<ProductResponse> products = productRepository.findByFeatured(FeaturedStatus.FEATURED).stream().map(ProductResponse::new).toList();
        List<CategoryResponse> categories = categoryRepository.findByDeleted(DeletedStatus.NOT_DELETED).stream().map(CategoryResponse::new).toList();
        List<BrandResponse> brands = brandRepository.findByDeleted(DeletedStatus.NOT_DELETED).stream().map(BrandResponse::new).toList();
        return new HomeResponse(products, categories, brands);
    }
}
