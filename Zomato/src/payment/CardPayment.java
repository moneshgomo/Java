
package payment;

public class CardPayment extends Payment {

    private String cardHolderName;

    public CardPayment(String foodName, double amount,
                       String cardHolderName) {

        super(foodName, amount);
        this.cardHolderName = cardHolderName;
    }

    @Override
    public void processPayment() {
        System.out.println("Payment Method: Card");
        System.out.println("Card Holder: " + cardHolderName);
        super.processPayment();
        System.out.println("Card payment successful!");
    }
}
