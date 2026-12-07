public class SpecialPizza extends Pizza {
    private boolean extraCheese;

    public SpecialPizza(String name, double price, String size, boolean extraCheese) {
        super(name, price, size);
        this.extraCheese = extraCheese;
    }
    @Override 

    public  void displayInfo(){
        super.displayInfo();
      if(extraCheese) System.out.println("Extra cheese added");
      else System.out.println("No extra cheese");

    }

  

}
