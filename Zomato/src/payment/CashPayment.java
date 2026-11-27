
package payment;

public class CashPayment extends Payment {

    public CashPayment(String foodName, double amount) {
        super(foodName, amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Payment Method: Cash on Delivery");
        super.processPayment();
        System.out.println("Payment will be collected upon delivery.");
    }
}
