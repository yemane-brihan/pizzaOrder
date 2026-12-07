public class Main {
      public static void main(String[] args) {
        Pizza pizza1 = new Pizza("Pepperoni", 250, "Medium");
        SpecialPizza sp = new SpecialPizza("Special pepperoni", 300, "Large",true);
        
        sp.getPrice();
        sp.displayInfo();
 

    }
}
