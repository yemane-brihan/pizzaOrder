import java.util.ArrayList;

public class Menu {
    private ArrayList<Pizza> menu = new ArrayList<>();

    public void addPizza(Pizza pizza) {
        menu.add(pizza);
     }

    public void displayMenu() {
        for (Pizza pizza : menu) {
            pizza.displayInfo();
            System.out.println("===============");
        }
    }

    // public void loadDefaultMenu(){
    //     addPizza(new Pizza("Pepe", 20, "medium"));
    //     addPizza(new SpecialPizza("Chiken", 1000, "Small", true));
    // }

    public Pizza getPizza(int index) {
        return menu.get(index);
    }

    public int getMenuSize(){
        return menu.size();
    }

}
