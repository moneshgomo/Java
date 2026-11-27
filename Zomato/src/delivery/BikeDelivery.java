package delivery;

public class BikeDelivery implements DeliveryService {

    @Override
    public void assignDeliveryPartner() {
        System.out.println("Bike delivery partner assigned.");
    }

    @Override
    public void calculateDeliveryTime() {
        System.out.println("Estimated delivery time: 30 minutes.");
    }

    @Override
    public void deliverOrder() {
        System.out.println("Order delivered by bike.");
    }
}