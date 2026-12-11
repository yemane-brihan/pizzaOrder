
public class CartItem {
    private Pizza pizza;
    private double subTotal;
    private int quantity;

    public CartItem(Pizza pizza, int quantity) {
        this.quantity = quantity;
        this.pizza = pizza;

    }

    public double subTotal() {
        subTotal = pizza.getPrice() * quantity;
        return subTotal;
    }

    public void displayCartItem() {
        pizza.displayInfo();
        
    }

    public Pizza getPizza() {
        return pizza;
    }

    public int getQuantity() {
        return quantity;
    }

}
