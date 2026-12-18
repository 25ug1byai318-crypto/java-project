public class UpiPayment implements PaymentMethod {
    private String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Payment through UPI");
        System.out.println("UPI ID: " + upiId);
        System.out.printf("Amount Paid: Rs.%.2f%n", amount);
    }
}
