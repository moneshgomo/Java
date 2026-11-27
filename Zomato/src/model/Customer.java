package model;

public class Customer {

    private String customerName;
    private String email;
    private String phoneNumber;
    private String address;

    private static final String COUNTRY_CODE = "+91";

    public Customer(String customerName, String email,
                    String phoneNumber, String address) {

        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public static String getCountryCode() {
        return COUNTRY_CODE;
    }
}