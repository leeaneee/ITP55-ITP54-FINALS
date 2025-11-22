package main.java.org.rocs.store.checkout.application.data.dao.item.impl;

import main.java.org.rocs.store.checkout.application.model.Item;

import java.util.List;

public interface CustomerDao {
    Item findItemById(String id);

    List<Item> findAll();
}
