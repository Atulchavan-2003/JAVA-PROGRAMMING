package Shopping_Cart.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import Shopping_Cart.entity.OrderItem;
import Shopping_Cart.service.OrderItemService;

@RestController
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @GetMapping("/api/order-items")
    public List<OrderItem> getAllOrderItems() {
        return orderItemService.getAllOrderItems();
    }
    
    @GetMapping("/api/order-items/{id}")
    public OrderItem getOrderItemById(@PathVariable int id) {
        return orderItemService.getOrderItemById(id);
    }
}