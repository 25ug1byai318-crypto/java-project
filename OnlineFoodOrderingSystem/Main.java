import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Restaurant restaurant = new Restaurant("Food Hub", "Bangalore");

        restaurant.getMenu().addItem(new Pizza(1, "Margherita Pizza", 250, "Medium"));
        restaurant.getMenu().addItem(new Pizza(2, "Farmhouse Pizza", 350, "Large"));
        restaurant.getMenu().addItem(new Burger(3, "Veg Burger", 120, true));
        restaurant.getMenu().addItem(new Burger(4, "Chicken Burger", 180, false));
        restaurant.getMenu().addItem(new Beverage(5, "Cold Coffee", 90, "300ml"));

        System.out.println("================================");
        System.out.println("   ONLINE FOOD ORDERING SYSTEM");
        System.out.println("================================");
        restaurant.displayRestaurant();

        System.out.print("\nEnter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        Customer customer = new Customer(id, name, phone);

        System.out.print("\nEnter Order ID: ");
        int orderId = sc.nextInt();

        Order order = new Order(orderId, customer, restaurant);

        restaurant.getMenu().displayMenu();
        System.out.println("\nEnter food item IDs to add (0 to finish).");

        while (true) {
            System.out.print("Enter Item ID: ");
            int itemId = sc.nextInt();
            if (itemId == 0) break;
            order.addItem(restaurant.getMenu().getItem(itemId));
        }

        if (orderChoiceIsDelivery(sc)) {
            sc.nextLine();
            System.out.print("Enter Delivery Address: ");
            String address = sc.nextLine();
            order.setOrderType(new DeliveryOrder(address));
        } else {
            order.setOrderType(new PickupOrder());
        }

        System.out.println("\nSelect Payment Method:");
        System.out.println("1. UPI");
        System.out.println("2. Card");
        System.out.println("3. Cash");
        System.out.print("Choice: ");
        int paymentChoice = sc.nextInt();
        sc.nextLine();

        switch (paymentChoice) {
            case 1:
                System.out.print("Enter UPI ID: ");
                order.setPaymentMethod(new UpiPayment(sc.nextLine()));
                break;
            case 2:
                System.out.print("Enter Card Number: ");
                String card = sc.nextLine().replaceAll("\\s+", "");
                if (!card.matches("\\d{4,19}")) {
                    System.out.println("Invalid card number.");
                    sc.close();
                    return;
                }
                order.setPaymentMethod(new CardPayment(card));
                break;
            case 3:
                order.setPaymentMethod(new CashPayment());
                break;
            default:
                System.out.println("Invalid payment method.");
                sc.close();
                return;
        }

        order.placeOrder();
        sc.close();
    }

    private static boolean orderChoiceIsDelivery(Scanner sc) {
        System.out.println("\nSelect Order Type:");
        System.out.println("1. Home Delivery");
        System.out.println("2. Restaurant Pickup");
        System.out.print("Choice: ");
        int choice = sc.nextInt();

        if (choice == 1) return true;
        if (choice == 2) return false;

        System.out.println("Invalid choice. Selecting restaurant pickup.");
        return false;
    }
}
