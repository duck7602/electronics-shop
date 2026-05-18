package com.shop.electronicshop.controller;

import com.shop.electronicshop.dto.request.ProductRequest;
import com.shop.electronicshop.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @Autowired
    private IProductService productService;

    @GetMapping("/pre")
    public ResponseEntity<?> initPre() {
        return new ResponseEntity<>(productService.initPre(), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> findAll(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(required = false) String name,
                                     @RequestParam(required = false) Integer categoryId,
                                     @RequestParam(required = false) Integer brandId) {

        return new ResponseEntity<>(productService.findAll(page, name, categoryId, brandId), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Integer id) {
        productService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping
    public ResponseEntity<?> createOrUpdate(@RequestParam(required = false) Integer id, @RequestParam String name,
                                            @RequestParam String description, @RequestParam(value = "file", required = false) MultipartFile file,
                                            @RequestParam(required = false) Long price, @RequestParam Integer quantity,
                                            @RequestParam(required = false) Integer categoryID, @RequestParam Integer brandID) {
        ProductRequest productRequest = new ProductRequest();
        productRequest.setId(id);
        productRequest.setName(name);
        productRequest.setDescription(description);
        productRequest.setQuantity(quantity);
        productRequest.setPrice(price);
        productRequest.setCategoryID(categoryID);
        productRequest.setBrandID(brandID);
        productService.createOrUpdate(productRequest, file);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findByID(@PathVariable int id) {
        return new ResponseEntity<>(productService.findByID(id), HttpStatus.OK);
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<?> getProductDetail(@PathVariable int id) {
        return new ResponseEntity<>(productService.getProductDetail(id), HttpStatus.OK);
    }

    @GetMapping("/shop")
    public ResponseEntity<?> getProductsInShop(@RequestParam(defaultValue = "0") int page,
                                               @RequestParam(required = false) String name,
                                               @RequestParam(required = false) String categoryCode,
                                               @RequestParam(required = false) List<String> brandCodes,
                                               @RequestParam(required = false) Integer priceMin,
                                               @RequestParam(required = false) Integer priceMax) {
        return new ResponseEntity<>(productService.getProductsInShop(page, name, categoryCode, brandCodes, priceMin, priceMax), HttpStatus.OK);
    }

    @GetMapping("/low-stock")
    public ResponseEntity<?> lowStock() {
        return new ResponseEntity<>(productService.lowStock(), HttpStatus.OK);
    }
}
