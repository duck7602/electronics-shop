package com.shop.electronicshop.controller;

import com.shop.electronicshop.dto.request.AuthRequest;
import com.shop.electronicshop.dto.request.ChangePasswordRequest;
import com.shop.electronicshop.dto.request.RegisterUserRequest;
import com.shop.electronicshop.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private IUserService userService;

    @PostMapping("/admin/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        return new ResponseEntity<>(userService.login(request, true), HttpStatus.OK);
    }
    //user

    @PostMapping("/user/login")
    public ResponseEntity<?> loginUser(@RequestBody AuthRequest request) {
        return new ResponseEntity<>(userService.login(request, false), HttpStatus.OK);
    }

    @PostMapping("/user/register")
    public ResponseEntity<?> register(@RequestBody RegisterUserRequest request) {
        userService.register(request);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/user/change-password")
    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordRequest request) {
        userService.changePassword(request);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/user/forget-password")
    public ResponseEntity<?> forgetPassword(@RequestBody RegisterUserRequest request) {
        userService.forgetPassword(request);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
