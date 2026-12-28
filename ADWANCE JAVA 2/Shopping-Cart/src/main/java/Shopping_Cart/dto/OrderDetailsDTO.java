
package Shopping_Cart.dto;

import java.util.List;

public class OrderDetailsDTO {

    private int orderId;
    private String status;
    private double totalAmount;
    private List<OrderItemDTO> items;

    public OrderDetailsDTO() {
    }

    public OrderDetailsDTO(int orderId, String status,
                           double totalAmount,
                           List<OrderItemDTO> items) {
        this.orderId = orderId;
        this.status = status;
        this.totalAmount = totalAmount;
        this.items = items;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public List<OrderItemDTO> getItems() {
        return items;
    }
}
