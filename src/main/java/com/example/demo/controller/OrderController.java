 package com.example.demo.controller;

import com.example.demo.model.Order;
import com.example.demo.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    // ➕ Create a new Order
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return orderRepository.save(order);
    }

    // 📋 Get all Orders
    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // 🔍 Get Order by ID
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    // ✏️ Update Order
    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable Long id, @RequestBody Order updatedOrder) {
        return orderRepository.findById(id).map(order -> {
            order.setCountry(updatedOrder.getCountry());
            order.setCity(updatedOrder.getCity());
            order.setProducts(updatedOrder.getProducts());
            order.setQuantity(updatedOrder.getQuantity());
            order.setAmount(updatedOrder.getAmount());
            order.setStatus(updatedOrder.getStatus());
            order.setPaymentMethod(updatedOrder.getPaymentMethod());
            order.setCustomerName(updatedOrder.getCustomerName());
            order.setShippingAddress(updatedOrder.getShippingAddress());
            return orderRepository.save(order);
        }).orElse(null);
    }

    // ❌ Delete Order
    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {
        orderRepository.deleteById(id);
        return "Order deleted successfully!";
    }
}
