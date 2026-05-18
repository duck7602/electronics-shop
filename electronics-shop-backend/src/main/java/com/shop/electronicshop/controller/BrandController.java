package com.shop.electronicshop.controller;

import com.shop.electronicshop.dto.request.BrandRequest;
import com.shop.electronicshop.service.IBrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("api/v1/brands")
@Validated
public class BrandController {
    @Autowired
    private IBrandService brandService;

    @GetMapping
    public ResponseEntity<?> load(@RequestParam(defaultValue = "0") int page,
                                  @RequestParam(required = false) String name,
                                  @RequestParam(required = false) String description) {
        return new ResponseEntity<>(brandService.load(page, name, description), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Integer id) {
        brandService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping
    public ResponseEntity<?> createOrUpdate(@RequestParam(required = false) Integer id, @RequestParam String code, @RequestParam String name, @RequestParam String description, @RequestParam(value = "file", required = false) MultipartFile file) {
        BrandRequest brandRequest = new BrandRequest();
        brandRequest.setId(id);
        brandRequest.setCode(code);
        brandRequest.setName(name);
        brandRequest.setDescription(description);
        brandService.createOrUpdate(brandRequest, file);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findByID(@PathVariable int id) {
        return new ResponseEntity<>(brandService.findByID(id), HttpStatus.OK);
    }
}
