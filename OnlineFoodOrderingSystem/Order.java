import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private Customer customer;
    private Restaurant restaurant;
    private List<FoodItem> orderedItems = new ArrayList<>();
    private PaymentMethod paymentMethod;
    private OrderType orderType;

    public Order(int orderId, Customer customer, Restaurant restaurant) {
        this.orderId = orderId;
        this.customer = customer;
        this.restaurant = restaurant;
    }

    public void addItem(FoodItem item) {
        if (item != null) {
            orderedItems.add(item);
            System.out.println(item.getName() + " added to cart.");
        } else {
            System.out.println("Invalid food item ID.");
        }
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }

    public double calculateTotal() {
        double total = 0.0;
        for (FoodItem item : orderedItems) {
            total += item.getPrice();
        }
        if (orderType != null) {
            total += orderType.getAdditionalCharge();
        }
        return total;
    }

    public void placeOrder() {
        if (orderedItems.isEmpty()) {
            System.out.println("Cart is empty. Cannot place order.");
            return;
        }
        if (paymentMethod == null || orderType == null) {
            System.out.println("Payment method or order type is missing.");
            return;
        }

        System.out.println("\n========== ORDER DETAILS ==========");
        System.out.println("Order ID: " + orderId);
        customer.displayCustomer();
        restaurant.displayRestaurant();

        System.out.println("\nOrdered Items:");
        for (FoodItem item : orderedItems) {
            item.displayDetails();
        }

        orderType.processOrder();
        double total = calculateTotal();

        System.out.printf("%nTotal Amount: Rs.%.2f%n", total);
        System.out.println("\n------ PAYMENT ------");
        paymentMethod.pay(total);
        System.out.println("\nOrder placed successfully!");
    }
}
