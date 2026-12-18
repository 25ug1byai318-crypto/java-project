public class CardPayment implements PaymentMethod {
    private String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Payment through Debit/Credit Card");
        System.out.println("Card ending: "
                + cardNumber.substring(cardNumber.length() - 4));
        System.out.printf("Amount Paid: Rs.%.2f%n", amount);
    }
}
