package com.shop.electronicshop.controller;

import com.shop.electronicshop.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private IUserService userService;

    @GetMapping
    public ResponseEntity<?> getUsers(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(required = false) String username,
                                      @RequestParam(required = false) String fullname,
                                      @RequestParam(required = false) String email,
                                      @RequestParam(required = false) String phone) {
        return new ResponseEntity<>(userService.findAll(page, username, fullname, email, phone), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable Integer id) {
        userService.changeStatus(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
