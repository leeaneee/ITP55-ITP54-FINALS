package main.java.org.rocs.store.checkout.application.model;

import main.java.org.rocs.store.checkout.application.data.dao.item.impl.ItemDao;
import main.java.org.rocs.store.checkout.application.data.dao.item.impl.ItemDaoImpl;

import java.util.List;

public class SystemCheckoutApplication {

    public static void main(String[] args) {

        ItemDao itemDao = new ItemDaoImpl();

        System.out.println("Finding All Items");
        List<Item> items = itemDao.findAll();

        if (items.isEmpty()) {
            System.out.println("Item not Found.");
        } else {
            for (Item item : items) {
                System.out.println("Found: " + item.toString());
            }
            String targetId = "1";
            System.out.println("Find item with ID: " + targetId + "");

            Item foundItem = itemDao.findItemById(targetId);

            if (foundItem != null) {
                System.out.println("Found: " + foundItem.toString());
            } else {
                System.out.println("Item ID " + targetId + " is not found.");
            }
        }
    }
        }

