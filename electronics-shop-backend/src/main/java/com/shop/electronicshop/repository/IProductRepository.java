package com.shop.electronicshop.repository;

import com.shop.electronicshop.entity.FeaturedStatus;
import com.shop.electronicshop.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

public interface IProductRepository extends JpaRepository<Product, Integer>, JpaSpecificationExecutor<Product> {
    List<Product> findByFeatured(FeaturedStatus featured);

    List<Product> findByCategoryId(Integer categoryId);

    List<Product> findByIdIn(Collection<Integer> ids);

    List<Product> findByQuantityLessThan(Integer quantity);
}
