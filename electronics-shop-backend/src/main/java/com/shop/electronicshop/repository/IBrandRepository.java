package com.shop.electronicshop.repository;

import com.shop.electronicshop.entity.Brand;
import com.shop.electronicshop.entity.DeletedStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface IBrandRepository extends JpaRepository<Brand, Integer>, JpaSpecificationExecutor<Brand> {
    boolean existsByNameAndIdNot(String name, Integer id);

    List<Brand> findByDeleted(DeletedStatus deleted);
}
