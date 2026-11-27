package delivery;

public class CarDelivery implements DeliveryService {

    @Override
    public void assignDeliveryPartner() {
        System.out.println("Car delivery partner assigned.");
    }

    @Override
    public void calculateDeliveryTime() {
        System.out.println("Estimated delivery time: 20 minutes.");
    }

    @Override
    public void deliverOrder() {
        System.out.println("Order delivered by car.");
    }
}