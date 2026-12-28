package Shopping_Cart.service;

import java.util.List;

import org.springframework.stereotype.Service;

import Shopping_Cart.entity.OrderItem;
import Shopping_Cart.repository.OrderItemRepository;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public List<OrderItem> getAllOrderItems() {
        return orderItemRepository.findAll();
    }
    
    public OrderItem getOrderItemById(int id) {
        return orderItemRepository.findById(id).orElse(null);
    }
}