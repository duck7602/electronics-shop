package com.shop.electronicshop.controller;

import com.shop.electronicshop.dto.request.OrderRequest;
import com.shop.electronicshop.service.IOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
@Tag(name = "Order API", description = "Quản lý đơn hàng")
public class OrderController {

    @Autowired
    private IOrderService orderService;

    @GetMapping()
    @Operation(summary = "Danh sách đơn hàng", description = "Trả về tất cả đơn hàng")
    public ResponseEntity<?> getAllOrdersByUser(@RequestParam String status) {
        return new ResponseEntity<>(orderService.getAllOrdersByUser(status), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderDetail(@PathVariable Integer id) {
        return new ResponseEntity<>(orderService.getOrderDetail(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest request) {
        orderService.createOrder(request);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> changeStatus(@PathVariable Integer id, @RequestParam String status) {
        orderService.changeStatus(id, status);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/admin")
    public ResponseEntity<?> getAllOrdersByAdmin(@RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(required = false) String fullName,
                                                 @RequestParam(required = false) String username,
                                                 @RequestParam(required = false) String phone,
                                                 @RequestParam(required = false) String status,
                                                 @RequestParam(required = false) String orderDateStart,
                                                 @RequestParam(required = false) String orderDateEnd) {
        return new ResponseEntity<>(orderService.getAllOrdersByAdmin(page, fullName, username, phone, status, orderDateStart, orderDateEnd), HttpStatus.OK);
    }

    @PutMapping("/admin/{id}/status")
    public ResponseEntity<?> changeStatusInAdmin(@PathVariable Integer id, @RequestParam String status) {
        orderService.changeStatusInAdmin(id, status);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/revenue")
    public ResponseEntity<?> revenue(@RequestParam(required = false) String from,
                                                 @RequestParam(required = false) String to) {
        return new ResponseEntity<>(orderService.revenue(from, to), HttpStatus.OK);
    }
}
