
import java.util.ArrayList;

public class Cart {

    private int quantity;
    private ArrayList<CartItem> items = new ArrayList<>();

    public void addToCart(CartItem cartitem) {

        items.add(cartitem);
    }

    public void displayCart() {
        for (CartItem cartitem : items) {
            cartitem.getPizza().displayInfo();
        }
    }

    public double calculateTotal(int quantity) {
        double total = 0;
        for (CartItem carditem : items) {
            total += carditem.subTotal();
        }
        return total;
    }

    public void setQunatity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }
}
