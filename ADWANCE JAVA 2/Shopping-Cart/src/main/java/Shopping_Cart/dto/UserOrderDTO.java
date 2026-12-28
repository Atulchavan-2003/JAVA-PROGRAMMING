
package Shopping_Cart.dto;

public class UserOrderDTO {

    private int orderId;
    private String status;
    private double totalAmount;

    public UserOrderDTO() {
    }

    public UserOrderDTO(int orderId, String status, double totalAmount) {
        this.orderId = orderId;
        this.status = status;
        this.totalAmount = totalAmount;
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
}
