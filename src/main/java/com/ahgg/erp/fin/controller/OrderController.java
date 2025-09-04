package com.ahgg.erp.fin.controller;

import com.ahgg.erp.fin.dto.OrderCountDto;
import com.ahgg.erp.fin.dto.OrderDto;
import com.ahgg.erp.fin.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDto> createOrder(@RequestBody OrderDto orderDto) {
        return orderService.createOrder(orderDto);
    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> readAllOrders() {
        return orderService.readAllOrders();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> readOrder(@PathVariable Long id) {
        return orderService.readOrder(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderDto> updateOrder(@PathVariable Long id, @RequestBody OrderDto orderDto) {
        return orderService.updateOrder(id, orderDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<OrderDto> softDeleteOrder(@PathVariable Long id) {
        return orderService.softDeleteOrder(id);
    }

    @GetMapping("/count")
    public ResponseEntity<OrderCountDto> getAllOrdersCount() {
        Long orderCount = orderService.getCountOfAllOrders();
        OrderCountDto response = new OrderCountDto("Total orders", orderCount);
        return ResponseEntity.ok(response);
    }

}
