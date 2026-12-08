
import java.util.Date;

public class Order {
    private int quantity;
    private int orderId;
    private double totalPrice;
    private Date orderDate;
    private String paymentStatus;

    public void getCustemersInfo(Customer customer) {
        customer.displayInfo();

    }

    public void totalPrice(Cart cart) {

        System.out.println(cart.calculateTotal(cart.getQuantity()));
    }
}
