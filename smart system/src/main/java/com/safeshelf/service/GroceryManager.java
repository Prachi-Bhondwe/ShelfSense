
package com.safeshelf.service;

import com.safeshelf.model.GroceryItem;
import java.util.ArrayList;

public class GroceryManager {

    // Store multiple grocery items
    private ArrayList<GroceryItem> groceryList = new ArrayList<>();

    // Add Grocery
    public void addItem(GroceryItem item) {

        groceryList.add(item);

        System.out.println("Grocery added successfully!");
    }

    // View All Groceries
    public void viewAllItems() {

        if (groceryList.isEmpty()) {
            System.out.println("No grocery items available.");
            return;
        }

        for (GroceryItem item : groceryList) {

            System.out.println("------------------------");

            System.out.println("ID: " + item.getId());
            System.out.println("Name: " + item.getName());
            System.out.println("Category: " + item.getCategory());
            System.out.println("Quantity: " + item.getQuantity()
                    + " " + item.getUnit());
            System.out.println("Price: " + item.getPurchasePrice());
            System.out.println("Expiry Date: " + item.getExpiryDate());
        }
    }

    // Search Grocery by ID
    public GroceryItem searchById(int id) {

        for (GroceryItem item : groceryList) {

            if (item.getId() == id) {
                return item;
            }
        }

        return null;
    }

    // Delete Grocery by ID
    public boolean deleteById(int id) {

        for (int i = 0; i < groceryList.size(); i++) {

            if (groceryList.get(i).getId() == id) {

                groceryList.remove(i);

                return true;
            }
        }

        return false;
    }

    // Get all grocery items
    public ArrayList<GroceryItem> getAllItems() {

        return groceryList;
    }

}
