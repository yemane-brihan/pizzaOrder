import java.util.Scanner;

public class Customer {
    private String name;
    private String address;
    private int phone;
    private String email;
       

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        if (email.contains("@")) {
            this.email = email;
        } else
            System.out.println("Invalid Email.");
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }
 public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
    public void enterUsersInfo(Scanner scanner) {

     
        System.out.println("Enter Name:");
        String name = scanner.nextLine();
        System.out.println("Address");
        String address = scanner.nextLine();
        System.out.println("Phone:");
        int phone = scanner.nextInt();
        System.out.println("Email should include @");
        scanner.nextLine();
        String email = scanner.nextLine();

        setName(name);
        setAddress(address);
        setEmail(email);
        setPhone(phone);

    }

   
     
}