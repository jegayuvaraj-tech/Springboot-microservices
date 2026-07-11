package com.example.orderService.service;

import com.example.orderService.client.UserClient;
import com.example.orderService.entity.Order;
import com.example.orderService.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;
import com.example.orderService.dto.User;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final UserClient userClient;

    public OrderService(OrderRepository repository,
                        UserClient userClient) {

        this.repository = repository;
        this.userClient= userClient;
    }

    public Order saveOrder(Order order){

        return repository.save(order);
    }
    public List<Order> getAllOrders(){

        return repository.findAll();
    }
  public User getUser(Long id) {
      return userClient.getUserById(id);
  }
//                  restTemplate.getForObject(
//                "http://localhost:8081/users/" + userId,
//                User.class
//        );

    }
