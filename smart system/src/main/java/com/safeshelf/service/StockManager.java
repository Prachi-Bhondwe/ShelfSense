
package com.safeshelf.service;

import com.safeshelf.model.GroceryItem;

public class StockManager {

    private double minimumStock = 2.0;

    public void checkStock(GroceryItem item) {

        if (item.getQuantity() <= minimumStock) {

            System.out.println(
                    "LOW STOCK ALERT! "
                            + item.getName()
                            + " stock is running low."
            );

        } else {

            System.out.println(
                    item.getName() + " stock is sufficient."
            );
        }
    }

    public void updateStock(
            GroceryItem item, double newQuantity) {

        if (newQuantity < 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        item.setQuantity(newQuantity);

        System.out.println(
                "Stock updated successfully!"
        );
    }
}

