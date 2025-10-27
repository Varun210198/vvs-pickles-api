package com.vvspickles.vvspickles.services;

import com.vvspickles.vvspickles.models.Order;
import com.vvspickles.vvspickles.repositories.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepo;

    public OrderService(OrderRepository repo) {
        this.orderRepo = repo;
    }

    public Order placeOrder(Order order) {
        order.setStatus("PENDING");
        return orderRepo.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    public Order updateStatus(Long orderId, String status) {
        Order o = orderRepo.findById(orderId).orElse(null);
        if (o != null) {
            o.setStatus(status);
            orderRepo.save(o);
        }
        return o;
    }
}
