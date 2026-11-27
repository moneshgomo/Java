package payment;

public class Payment {

    protected String foodName;
    protected double amount;

    public Payment(String foodName, double amount) {
        this.foodName = foodName;
        this.amount = amount;
    }

    public void processPayment() {
        System.out.println("Processing payment...");
        System.out.println("Food: " + foodName);
        System.out.println("Amount: ₹" + amount);
    }

}
