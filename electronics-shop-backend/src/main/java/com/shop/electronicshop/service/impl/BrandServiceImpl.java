package com.shop.electronicshop.service.impl;

import com.shop.electronicshop.entity.Brand;
import com.shop.electronicshop.entity.DeletedStatus;
import com.shop.electronicshop.repository.IBrandRepository;
import com.shop.electronicshop.dto.request.BrandRequest;
import com.shop.electronicshop.dto.response.BrandResponse;
import com.shop.electronicshop.service.IBrandService;
import com.shop.electronicshop.utils.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Objects;
import java.util.Optional;

@Service
public class BrandServiceImpl implements IBrandService {

    @Value("${upload.dir}")
    private String uploadDirName;

    @Autowired
    private IBrandRepository brandRepository;

    @Override
    public Page<BrandResponse> load(int page, String name, String description) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("id").descending());

        Specification<Brand> spec = (root, query, cb) -> cb.conjunction();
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

        Page<Brand> brandPage = brandRepository.findAll(spec, pageable);
        return brandPage.map(BrandResponse::new);
    }

    @Override
    public void deleteById(Integer id) {
        Optional<Brand> oBrand = brandRepository.findById(id);
        if (oBrand.isEmpty()) {
            throw new RuntimeException("Brand not found");
        }
        Brand brand = oBrand.get();
        brand.setDeleted(DeletedStatus.DELETED);
        brandRepository.save(brand);
    }

    @Override
    public void createOrUpdate(BrandRequest request, MultipartFile file) {
        Brand brand = new Brand();
        if (Objects.nonNull(request.getId())) {
            Optional<Brand> oCategory = brandRepository.findById(request.getId());
            if (oCategory.isEmpty()) {
                throw new RuntimeException("Category not found");
            }
            brand = oCategory.get();
        }
        if (brandRepository.existsByNameAndIdNot(request.getName(), request.getId())) {
            throw new RuntimeException("Category name exists");
        }
        brand.setCode(request.getCode());
        brand.setName(request.getName());
        brand.setDescription(request.getDescription());
        brand.setDeleted(DeletedStatus.NOT_DELETED);
        if (Objects.nonNull(file)) {
            brand.setImageUrl(FileUtils.saveImageToFolder("brand", uploadDirName, file));
        }

        brandRepository.save(brand);
    }

    @Override
    public BrandResponse findByID(int id) {
        Optional<Brand> oBrand = brandRepository.findById(id);
        if (oBrand.isEmpty()) {
            throw new RuntimeException("Brand not found");
        }
        return new BrandResponse(oBrand.get());
    }
}
