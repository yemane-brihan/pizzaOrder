import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu();
        Cart cart = new Cart();
        menu.loadDefaultMenu();

        int choise = 0;
        while (choise != 4) {
            System.out.println("1.Dislay Menu");
            System.out.println("2.Add to cart");
            System.out.println("3.Dispaly Cart");
            System.out.println("4.Total price/Exit");
            choise = scanner.nextInt();
            switch (choise) {

                case 1:
                    menu.displayMenu();
                    break;

                case 2:
                    System.out.println("Enter Pizza number:");
                    if (scanner.hasNextInt()) {
                        int index = scanner.nextInt();
                        if (index >= 1 && index <= menu.getMenuSize()) {
                            Pizza selectePizza = menu.getPizza(index - 1);
                            cart.addToCart(selectePizza);
                            System.out.println("Pizza added to cart!");

                        

                    } else {
                        System.out.println("Invalid input");
                    }
                }
                else {
                            System.out.println("Please enter number");
                            scanner.next();
                        }
                    break;

                case 3:
                    cart.displayCart();

                    break;
                case 4:
                    System.out.println("Total Price: " + cart.calculateTotal());
                    break;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }

        }
        scanner.close();

    }
}
