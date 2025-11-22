package main.java.org.rocs.store.checkout.application.model;

public class Item {

    public Item() {
        this.id = id;
        this.desc = desc;
        this.unitPrice = unitPrice;
    }

    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private String desc;

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    private String unitPrice;

    public String getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(String unitPrice) {
        this.unitPrice = unitPrice;
    }

    @Override
    public String toString() {
        return "Item{" +
                "id='" + id + '\'' +
                ", desc='" + desc + '\'' +
                ", unitPrice='" + unitPrice + '\'' +
                '}';


    }
}
