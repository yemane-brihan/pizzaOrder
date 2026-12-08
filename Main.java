import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu();
        Cart cart = new Cart();
        menu.loadDefaultMenu();

        boolean isSelected = false;
        int quantity = 1;
        int choise = 0;

        while (choise != 5) {
            System.out.println("1.Dislay Menu");
            System.out.println("2.Add to cart");
            System.out.println("3.Dispaly Cart");
            System.out.println("4.Order");
            System.out.println("5.Total price/Exit With out order");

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
                            System.out.println("Enter Quantity");
                            quantity = scanner.nextInt();
                            cart.setQunatity(quantity);

                            cart.addToCart(selectePizza);
                            System.out.println("Pizza added to cart!");
                            System.out.println("Total price:" + cart.calculateTotal(cart.getQuantity()));

                            isSelected = true;

                        } else {
                            System.out.println("Invalid input\n");
                        }
                    } else {
                        System.out.println("Please enter number\n");
                        scanner.next();
                    }
                    break;

                case 3:
                    cart.displayCart();

                    break;

                case 4:
                    if (isSelected) {
                        Customer customer = new Customer();
                        customer.enterUsersInfo(scanner);
                        customer.displayInfo();
                        

                        Order order = new Order();
                        order.getCustemersInfo(customer);
                        order.totalPrice(cart);
                    }

                    else
                        System.out.println("You have not select yet please select first\n");

                    break;
                case 5:
                    System.out.println("Total Price: " + cart.calculateTotal(cart.getQuantity()));
                    break;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }

        }
        scanner.close();

    }
}
