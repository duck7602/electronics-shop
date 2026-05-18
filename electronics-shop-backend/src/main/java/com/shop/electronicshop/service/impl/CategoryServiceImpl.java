package com.shop.electronicshop.service.impl;

import com.shop.electronicshop.entity.Category;
import com.shop.electronicshop.entity.DeletedStatus;
import com.shop.electronicshop.repository.ICategoryRepository;
import com.shop.electronicshop.dto.request.CategoryRequest;
import com.shop.electronicshop.dto.response.CategoryResponse;
import com.shop.electronicshop.service.ICategoryService;
import jakarta.transaction.Transactional;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
@Transactional
public class CategoryServiceImpl implements ICategoryService {

    @Autowired
    private ICategoryRepository categoryRepository;

    @Override
    public Page<CategoryResponse> load(int page, String name, String description) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("id").descending());

        Specification<Category> spec = (root, query, cb) -> cb.conjunction();
        spec = spec.and((root, query, cb) ->
                cb.like(cb.lower(root.get("deleted")), "NOT_DELETED"));

        if (StringUtils.isNotEmpty(name)) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
        }

        if (StringUtils.isNotEmpty(description)) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("description")), "%" + description.toLowerCase() + "%"));
        }

        Page<Category> categoryPage = categoryRepository.findAll(spec, pageable);
        return categoryPage.map(CategoryResponse::new);
    }

    @Override
    public void deleteById(Integer id) {
        Optional<Category> oCategory = categoryRepository.findById(id);
        if (oCategory.isEmpty()) {
            throw new RuntimeException("Category not found");
        }
        Category category = oCategory.get();
        category.setDeleted(DeletedStatus.DELETED);
        categoryRepository.save(category);
    }

    @Override
    public void createOrUpdate(CategoryRequest request) {
        Category category = new Category();
        if (Objects.nonNull(request.getId())) {
            Optional<Category> oCategory = categoryRepository.findById(request.getId());
            if (oCategory.isEmpty()) {
                throw new RuntimeException("Category not found");
            }
            category = oCategory.get();
        }
        if (categoryRepository.existsByNameAndIdNot(request.getName(), request.getId())) {
            throw new RuntimeException("Category name exists");
        }
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setCode(request.getCode());
        category.setIcon(request.getIcon());
        category.setDeleted(DeletedStatus.NOT_DELETED);
        categoryRepository.save(category);
    }

    @Override
    public CategoryResponse findByID(int id) {
        Optional<Category> oCategory = categoryRepository.findById(id);
        if (oCategory.isEmpty()) {
            throw new RuntimeException("Category not found");
        }
        return new CategoryResponse(oCategory.get());
    }
}
