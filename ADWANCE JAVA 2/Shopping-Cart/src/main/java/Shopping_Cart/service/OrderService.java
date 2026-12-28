package Shopping_Cart.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import Shopping_Cart.dto.OrderDetailsDTO;
import Shopping_Cart.dto.OrderItemDTO;
import Shopping_Cart.dto.UserOrderDTO;
import Shopping_Cart.entity.CartItem;
import Shopping_Cart.entity.Order;
import Shopping_Cart.entity.OrderItem;
import Shopping_Cart.entity.Product;
import Shopping_Cart.entity.User;
import Shopping_Cart.repository.CartItemRepository;
import Shopping_Cart.repository.OrderItemRepository;
import Shopping_Cart.repository.OrderRepository;
import Shopping_Cart.repository.ProductRepository;
import jakarta.transaction.Transactional;

@Service
public class OrderService {

	private final OrderRepository orderRepository;
    
	private final CartItemRepository cartItemRepository;
	
	private final ProductRepository productRepository;
	
	private final CartItemService cartItemService;
	
	private final OrderItemRepository orderItemRepository;
	
	public OrderService(
			OrderRepository orderRepository,
			ProductRepository productRepository,
			CartItemRepository cartItemRepository,
			CartItemService cartItemService,
			
			OrderItemRepository orderItemRepository
			) {
		
		this.orderRepository = orderRepository;
		this.productRepository= productRepository;
		this.cartItemRepository=cartItemRepository;
		this.cartItemService = cartItemService;
		this.orderItemRepository = orderItemRepository;
	}
	
	public Order addOrder(Order order) {
		return orderRepository.save(order);
	}
	
	public List<Order> getAllOrder(){
		return orderRepository.findAll();
	}
	
	public Order getOrderById(int id ) {
		return orderRepository.findById(id).orElse(null);
	}
	
	public Order updateOrder(int id , Order order) {
		      order.setId(id);
		      return orderRepository.save(order);
	}
	
	public String deleteById(int id ) {
		orderRepository.deleteById(id);
		return "Order deleted successfully";
	}

	public List<Order> getOrdersByUserId(int userId) {
		return orderRepository.findByUser_Id(userId);
	}

	public Order placeOrder(int cartId) {
		
		List<CartItem> cartItems = cartItemRepository.findByCart_Id(cartId);
		
		if (cartItems.isEmpty()) {
			throw new RuntimeException("Cart Items is Empty");
		}
		
		Order order = new Order();

		User user = cartItems.get(0).getCart().getUser();
		order.setUser(user);

		order.setStatus("PLACED");
		
		 order = orderRepository.save(order);
		 
		   double totalAmount = 0;
		
		   for (CartItem item : cartItems) {

			    Product product = item.getProduct();

			    int newStock = product.getStock() - item.getQuantity();

			    if (newStock < 0) {
			        throw new RuntimeException("Not enough stock");
			    }

			    totalAmount =
			            totalAmount
			            + (product.getPrice() * item.getQuantity());

			    product.setStock(newStock);

			    productRepository.save(product);

			    OrderItem orderItem = new OrderItem();

			    orderItem.setOrder(order);
		        orderItem.setProduct(product);
		        orderItem.setQuantity(item.getQuantity());
		        orderItem.setPrice(product.getPrice());

			    orderItemRepository.save(orderItem);
			}
		   
		
		

		    order.setTotalAmount(totalAmount);
	
		    
		    Order savedOrder = orderRepository.save(order);

		    cartItemService.clearCart(cartId);

		    return savedOrder;
		    	
	}
	
	
	public Order getOrderDetails(int orderId) {
	    return orderRepository.findById(orderId).orElse(null);
	}
	

	public OrderDetailsDTO getOrderDetailsWithItems(int orderId) {

		Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));

		List<OrderItem> orderItems =
				orderItemRepository.findByOrder_Id(orderId);

		List<OrderItemDTO> itemDTOs = new ArrayList<>();

		for (OrderItem item : orderItems) {

			OrderItemDTO itemDTO = new OrderItemDTO(
					item.getProduct().getId(),
					item.getProduct().getName(),
					item.getQuantity(),
					item.getPrice()
			);

			itemDTOs.add(itemDTO);
		}

		return new OrderDetailsDTO(
				order.getId(),
				order.getStatus(),
				order.getTotalAmount(),
				itemDTOs
		);
	}
	
	

	public List<UserOrderDTO> getUserOrderHistory(int userId) {

		List<Order> orders = orderRepository.findByUser_Id(userId);

		List<UserOrderDTO> orderDTOs = new ArrayList<>();

		for (Order order : orders) {

			UserOrderDTO dto = new UserOrderDTO(
					order.getId(),
					order.getStatus(),
        				order.getTotalAmount()
			);

			orderDTOs.add(dto);
		}
		
		return orderDTOs;
	}


	@Transactional
	public Order cancelOrder(int orderId) {

		Order order = orderRepository.findById(orderId)
				.orElseThrow(() ->
					new RuntimeException("Order not found"));

		if ("CANCELLED".equalsIgnoreCase(order.getStatus())) {
			throw new RuntimeException("Order is already cancelled");
		}

		if (!"PLACED".equalsIgnoreCase(order.getStatus())) {
			throw new RuntimeException("Order cannot be cancelled");
		}

		List<OrderItem> items =
				orderItemRepository.findByOrder_Id(orderId);

		for (OrderItem item : items) {

			Product product = item.getProduct();

			product.setStock(
					product.getStock() + item.getQuantity()
			);

			productRepository.save(product);
		}

		order.setStatus("CANCELLED");

		return orderRepository.save(order);
	}


	
}
