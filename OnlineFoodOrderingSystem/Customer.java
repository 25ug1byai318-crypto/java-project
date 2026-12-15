public class Customer {
    private int customerId;
    private String name;
    private String phone;

    public Customer(int customerId, String name, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
    }

    public void displayCustomer() {
        System.out.println("\nCustomer ID: " + customerId);
        System.out.println("Customer Name: " + name);
        System.out.println("Phone: " + phone);
    }
}
