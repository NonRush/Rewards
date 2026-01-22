package com.retailer.rewards.Service;

import com.retailer.rewards.Entity.Orders;
import com.retailer.rewards.Entity.User;
import com.retailer.rewards.Repository.OrdersRepository;
import com.retailer.rewards.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdersService {

    private final OrdersRepository ordersRepository;
    private final UserRepository userRepository;

    @Autowired
    public OrdersService(OrdersRepository ordersRepository, UserRepository userRepository) {
        this.ordersRepository = ordersRepository;
        this.userRepository = userRepository;
    }

    public void createOrders(Orders orders){
        ordersRepository.save(orders);
    }

    public List<Orders> getAllOrderss(){
        return ordersRepository.findAll();
    }

    public Orders getOrders(Long id){
        return ordersRepository.findById(id).orElseThrow(() -> new RuntimeException("Orders not found"));
    }

    public Orders updateOrders(Long id, Orders orders){
        if(!ordersRepository.existsById(id)){
            throw new RuntimeException("Orders not found");
        }
        ordersRepository.save(orders);
        return orders;
    }

    public void deleteOrders(Long id){
        if(!ordersRepository.existsById(id)){
            throw new RuntimeException("Orders not found");
        }
        ordersRepository.deleteById(id);
    }

}
