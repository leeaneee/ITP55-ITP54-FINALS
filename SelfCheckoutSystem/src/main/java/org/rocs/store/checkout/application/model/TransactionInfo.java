package main.java.org.rocs.store.checkout.application.model;

public class TransactionInfo {

    public TransactionInfo(String transNumber, String id, String quantity) {
        this.transNumber = transNumber;
        this.id = id;
        this.quantity = quantity;
    }

    private String transNumber;
    public String getTransNumber() {
        return transNumber;
    }

    public void setTransNumber(String transNumber) {
        this.transNumber = transNumber;
    }

    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private String quantity;

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Item{" +
                ", transNumber='" + transNumber + '\'' +
                ", id='" + id + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}