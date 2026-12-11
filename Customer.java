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
        System.out.println("Name: " + getName());
        System.out.println("Address: " + getAddress());
        System.out.println("Phone: " + getPhone());
        System.out.println("Email: " + getEmail());
    }

    public void enterUsersInfo(Scanner scanner) {

        System.out.println("Enter Name:");
        scanner.nextLine();
        String name = scanner.nextLine();

        System.out.println("Address");
        String address = scanner.nextLine();

        System.out.println("Phone:");
        int phone = scanner.nextInt();

        scanner.nextLine();
        System.out.println("Email:");
        boolean isCorrect = true;
        while (isCorrect) {
            String email = scanner.nextLine();
            if (email.contains("@")) {
                this.email = email;
                isCorrect = false;

            } else {

                System.out.println("Email should include @");

            }

        }

        setName(name);
        setAddress(address);
        setEmail(email);
        setPhone(phone);

    }

}