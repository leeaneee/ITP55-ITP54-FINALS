package main.java.org.rocs.store.checkout.application.model;

public class CustomerInfo {

    public CustomerInfo(String id, String customer, String address, String contactNumber) {
        this.id = id;
        this.customer = customer;
        this.address = address;
        this.contactNumber = contactNumber;
    }

    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private String customer;

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    private String address;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    private String contactNumber;

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return "Item{" +
                ", customer='" + customer + '\'' +
                ", address='" + address + '\'' +
                ", contactNumber=" + contactNumber +
                '}';


    }
}
