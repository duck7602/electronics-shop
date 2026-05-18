package com.shop.electronicshop.controller;

import com.shop.electronicshop.dto.request.CartRequest;
import com.shop.electronicshop.service.ICartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/carts")
public class CartController {

    @Autowired
    private ICartService cartService;
    @GetMapping
    public ResponseEntity<?> getCart() {
        return new ResponseEntity<>(cartService.getCart(), HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<?> addToCart(@RequestBody CartRequest request) {
        cartService.updateCartItem(request);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
