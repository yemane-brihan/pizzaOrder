import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu();
        Cart cart = new Cart();

        menu.addPizza(new Pizza("vegitable", 2000));
        menu.addPizza(new Pizza("Chicken", 1000));
        menu.addPizza(new Pizza("Special pizza", 400));
        menu.addPizza(new Pizza("Spe", 200));
        menu.addPizza(new Pizza("Vegitable", 300));

        boolean isSelected = false;
        int quantity = 1;
        int choise = 0;

        while (choise != 5) {
            System.out.println("1.Dislay Menu");
            System.out.println("2.Add to cart");
            System.out.println("3.Dispaly Cart");
            System.out.println("4.Order");
            System.out.println("5.Total price/Exit With out order");

            if (scanner.hasNextInt()) {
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

                                CartItem cartitem = new CartItem(selectePizza, quantity);
                                cartitem.subTotal();
                                cartitem.displayCartItem();

                                cart.addToCart(cartitem);
                                System.out.println("Pizza added to cart!");
                                System.out.println("Total price:" + cart.calculateTotal(cart.getQuantity()));

                                System.out.println("===============");
                                isSelected = true;

                            } else {
                                System.out.println("Invalid input\n");
                            }
                        } else {
                            System.out.println("Please enter number\n");
                            System.out.println("===============");
                            scanner.next();
                        }
                        break;

                    case 3:
                        cart.displayCart();
                        System.out.println("===============");

                        break;

                    case 4:
                        if (isSelected) {
                            Customer customer = new Customer();
                            customer.enterUsersInfo(scanner);
                            customer.displayInfo();

                            Order order = new Order();
                            order.getCustemersInfo(customer);
                            order.totalPrice(cart);
                            System.out.println("===============");
                        }

                        else
                            System.out.println("You have not select yet please select first\n");

                        break;
                    case 5:
                        System.out.println("Thank YOu!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                        break;
                }

            } else {
                System.out.println("Please  Enter number");
                scanner.next();
            }

        }
        scanner.close();

    }
}
