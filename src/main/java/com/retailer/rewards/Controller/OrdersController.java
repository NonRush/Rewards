package com.retailer.rewards.Controller;

import com.retailer.rewards.Entity.Orders;
import com.retailer.rewards.Service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrdersController {

    private final OrdersService ordersService;

    @Autowired
    public OrdersController(OrdersService ordersService) {
        this.ordersService = ordersService;
    }

    @GetMapping
    public List<Orders> getAllOrderss(){
        return ordersService.getAllOrderss();
    }

    @GetMapping("/{id}")
    public Orders getOrdersById(@PathVariable Long id){
        return ordersService.getOrders(id);
    }

    @PostMapping
    public ResponseEntity<Orders> createOrders(@RequestBody Orders orders){
        ordersService.createOrders(orders);
        return new ResponseEntity<>(orders, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Orders updateOrders(@PathVariable Long id, @RequestBody Orders ordersDetails) {
        return ordersService.updateOrders(id, ordersDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteOrders(@PathVariable Long id) {
        ordersService.deleteOrders(id);
    }
}
