public class PickupOrder implements OrderType {
    @Override
    public void processOrder() {
        System.out.println("Order Type: Restaurant Pickup");
        System.out.println("Collect your order from the restaurant.");
        System.out.println("Pickup Fee: Rs.0");
    }

    @Override
    public double getAdditionalCharge() {
        return 0.0;
    }
}
