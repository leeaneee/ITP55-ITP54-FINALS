package main.java.org.rocs.store.checkout.application.model;

public class Transactions {

    public Transactions(String transNumber, String id, String transDate) {
        this.transNumber = transNumber;
        this.id = id;
        this.transDate = transDate;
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

    private String transDate;

    public String getTransDate() {
        return transDate;
    }

    public void setTransDate(String transDate) {
        this.transDate = transDate;
    }

    @Override
    public String toString() {
        return "Item{" +
                ", transNumber='" + transNumber + '\'' +
                ", id='" + id + '\'' +
                ", transDate=" + transDate +
                '}';
    }
}
