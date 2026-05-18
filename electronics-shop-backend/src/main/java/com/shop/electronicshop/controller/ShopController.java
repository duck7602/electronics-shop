package com.shop.electronicshop.controller;

import com.shop.electronicshop.service.IHomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/shops")
public class ShopController {

    @Autowired
    private IHomeService homeService;

    @GetMapping("home")
    public ResponseEntity<?> home() {
        return new ResponseEntity<>(homeService.home(), HttpStatus.OK);
    }
}
