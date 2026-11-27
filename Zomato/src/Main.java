import delivery.BikeDelivery;
import delivery.DeliveryService;
import enums.*;
import model.Customer;
import model.Developer;
import payment.Payment;
import payment.UPIPayment;
import service.CustomerService;

public class Main {

    public static void main(String[] args) {

        CustomerService customerService = new CustomerService();

        Customer customer = customerService.createCustomer(
                "Monesh",
                "monesh@gmail.com",
                "9876543210",
                "Puducherry"
        );

        System.out.println(customer.getCustomerName());
        System.out.println(customer.getEmail());
        System.out.println(customer.getPhoneNumber());
        System.out.println(customer.getAddress());


        Developer developer = new Developer(
                101,
                "Monesh",
                City.CHENNAI,
                State.TAMIL_NADU,
                Country.INDIA,
                4,
                "Java"
        );

        developer.displayDetails();

        Payment payment = new UPIPayment(
                "Chicken Biryani",
                250.00,
                "monesh@upi"
        );

        payment.processPayment();


        DeliveryService delivery = new BikeDelivery();

        delivery.assignDeliveryPartner();
        delivery.calculateDeliveryTime();
        delivery.deliverOrder();
    }
}