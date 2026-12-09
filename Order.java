
import java.util.Date;
import java.util.Random;

public class Order {
    private int orderId;
    private Date orderDate;

    public void getCustemersInfo(Customer customer) {
        customer.displayInfo();
        Random random = new Random();
        orderId = random.nextInt(100);

        System.out.println("Your id:" + orderId);
        System.out.println("You have orderd this product" +getDate() );

    }
    public Date getDate(){
        return orderDate;
    }

    public void totalPrice(Cart cart) {

        System.out.println("Total Price"+cart.calculateTotal(cart.getQuantity()));

    }
}
