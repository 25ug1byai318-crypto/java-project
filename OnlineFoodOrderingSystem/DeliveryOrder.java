public class DeliveryOrder implements OrderType {
    private String address;
    private static final double DELIVERY_FEE = 40.0;

    public DeliveryOrder(String address) {
        this.address = address;
    }

    @Override
    public void processOrder() {
        System.out.println("Order Type: Home Delivery");
        System.out.println("Delivery Address: " + address);
        System.out.println("Delivery Fee: Rs." + DELIVERY_FEE);
    }

    @Override
    public double getAdditionalCharge() {
        return DELIVERY_FEE;
    }
}
