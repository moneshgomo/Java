
package payment;

public class UPIPayment extends Payment {

    private String upiId;

    public UPIPayment(String foodName, double amount, String upiId) {
        super(foodName, amount);
        this.upiId = upiId;
    }

    @Override
    public void processPayment() {
        System.out.println("Payment Method: UPI");
        System.out.println("UPI ID: " + upiId);
        super.processPayment();
        System.out.println("UPI payment successful!");
    }
}
