package com.shop.electronicshop.repository;

import com.shop.electronicshop.entity.Category;
import com.shop.electronicshop.entity.DeletedStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface ICategoryRepository extends JpaRepository<Category, Integer>, JpaSpecificationExecutor<Category> {
    boolean existsByNameAndIdNot(String name, Integer id);

    List<Category> findByDeleted(DeletedStatus deleted);
}
