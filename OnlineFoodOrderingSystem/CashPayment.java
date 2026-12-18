public class CashPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Cash on Delivery selected");
        System.out.printf("Amount to be paid: Rs.%.2f%n", amount);
    }
}
