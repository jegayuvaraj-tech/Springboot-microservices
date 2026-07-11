package com.example.orderService.controller;

import com.example.orderService.entity.Order;
import com.example.orderService.service.OrderService;
import org.springframework.web.bind.annotation.*;
import com.example.orderService.dto.User;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service){
        this.service=service;
    }
    @PostMapping
    public Order saveOrder(@RequestBody Order order){
        return service.saveOrder(order);
    }
    @GetMapping
    public List<Order> getAllOrder(){
        return service.getAllOrders();
    }
    @GetMapping("/user/{id}")
    public User getUser(@PathVariable Long id){

        return service.getUser(id);

    }

}
