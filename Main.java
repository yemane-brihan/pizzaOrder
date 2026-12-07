import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu();
        menu.loadDefaultMenu();
        Cart cart = new Cart();

        menu.displayMenu();
        int index = scanner.nextInt();
        Pizza selectePizza = menu.getPizza(index);

        
        cart.addToCart(selectePizza);
        cart.displayCart();
        System.out.println("Total:" + cart.calculateTotal());
        scanner.close();

    }
}
