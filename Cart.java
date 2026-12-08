
import java.util.ArrayList;

public class Cart {
    private int quantity;
    private ArrayList<Pizza> items = new ArrayList<>();

    public void addToCart(Pizza pizza) {

        items.add(pizza);
    }

    public void displayCart() {
        for (Pizza pizza : items) {
            pizza.displayInfo();
        }
    }

    public double calculateTotal(int quantity) {
      double total =0;
      for(Pizza pizza:items){
        total+=pizza.getPrice()*quantity;
      }
      return  total;
    }

    public void setQunatity(int quantity){
        this.quantity = quantity;
    }

    public int getQuantity(){
        return quantity;
    }
}
