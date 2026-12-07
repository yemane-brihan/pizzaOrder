/**
 * Pizza
 */
public class Pizza {

    private String name;
    private double price;
    private String size;

    Pizza(String name, double price, String size) {
        this.name = name;
        this.price = price;
        this.size = size;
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

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void displayInfo() {
        System.out.println("Name:" + name);
        System.out.println("Price:" + price);
        System.out.println("Size:" + size);
    }

    public static void main(String[] args) {
        Pizza pizza1 = new Pizza("Pepperoni", 250, "Medium");
        pizza1.displayInfo();
        pizza1.setPrice(200);
        pizza1.displayInfo();

    }
}