
public class Pizza {

    private String name;
    private double price;


    Pizza(String name,double price){
        this.name = name;
        this.price = price;
    }


    public void setPrice(double price) {
        if (price > 0)
            this.price = price;
        else
            System.out.println("Please emter valid amount");

    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

  

    public void displayInfo() {
        System.out.println("Pizza:" + name);
        System.out.println("Price:" + price);

    }

  
}