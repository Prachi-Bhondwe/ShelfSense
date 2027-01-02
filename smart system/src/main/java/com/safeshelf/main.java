
package com.safeshelf;

import com.safeshelf.model.GroceryItem;
import com.safeshelf.service.GroceryManager;
import com.safeshelf.service.ExpiryChecker;
import com.safeshelf.service.StockManager;
import com.safeshelf.utility.InputValidator;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GroceryManager manager = new GroceryManager();
        ExpiryChecker expiryChecker = new ExpiryChecker();
        StockManager stockManager = new StockManager();
        InputValidator validator = new InputValidator();

        boolean running = true;

        System.out.println("==================================");
        System.out.println("       WELCOME TO SAFESHELF");
        System.out.println("==================================");

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Add Grocery");
            System.out.println("2. View All Groceries");
            System.out.println("3. Search Grocery");
            System.out.println("4. Delete Grocery");
            System.out.println("5. Check Expiry");
            System.out.println("6. Check Low Stock");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:

                    try {

                        System.out.print("Enter Grocery ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        if (!validator.isValidId(id)) {
                            System.out.println("Invalid ID!");
                            break;
                        }

                        System.out.print("Enter Grocery Name: ");
                        String name = scanner.nextLine();

                        if (!validator.isValidName(name)) {
                            System.out.println("Name cannot be empty!");
                            break;
                        }

                        System.out.print("Enter Category: ");
                        String category = scanner.nextLine();

                        System.out.print("Enter Quantity: ");
                        double quantity =
                                Double.parseDouble(scanner.nextLine());

                        if (!validator.isValidQuantity(quantity)) {
                            System.out.println("Invalid quantity!");
                            break;
                        }

                        System.out.print("Enter Unit: ");
                        String unit = scanner.nextLine();

                        System.out.print("Enter Price: ");
                        double price =
                                Double.parseDouble(scanner.nextLine());

                        if (!validator.isValidPrice(price)) {
                            System.out.println("Invalid price!");
                            break;
                        }

                        System.out.print("Purchase Date (YYYY-MM-DD): ");
                        LocalDate purchaseDate =
                                LocalDate.parse(scanner.nextLine());

                        System.out.print("Expiry Date (YYYY-MM-DD): ");
                        LocalDate expiryDate =
                                LocalDate.parse(scanner.nextLine());

                        if (!validator.isValidExpiryDate(
                                purchaseDate, expiryDate)) {

                            System.out.println("Invalid expiry date!");
                            break;
                        }

                        System.out.print("Storage Location: ");
                        String location = scanner.nextLine();

                        GroceryItem item = new GroceryItem(
                                id, name, category,
                                quantity, unit, price,
                                purchaseDate, expiryDate, location
                        );

                        manager.addItem(item);

                    } catch (NumberFormatException |
                             DateTimeParseException e) {

                        System.out.println("Invalid input format!");

                    }

                    break;

                case 2:

                    System.out.println("\nALL GROCERY ITEMS");
                    manager.viewAllItems();
                    break;

                case 3:

                    System.out.print("Enter Grocery ID to search: ");
                    try {

                        int searchId =
                                Integer.parseInt(scanner.nextLine());

                        GroceryItem found =
                                manager.searchById(searchId);

                        if (found != null) {
                            System.out.println("Found: "
                                    + found.getName());
                        } else {
                            System.out.println("Grocery not found!");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID!");
                    }

                    break;

                case 4:

                    System.out.print("Enter ID to delete: ");

                    try {

                        int deleteId =
                                Integer.parseInt(scanner.nextLine());

                        boolean deleted =
                                manager.deleteById(deleteId);

                        if (deleted) {
                            System.out.println("Deleted successfully!");
                        } else {
                            System.out.println("Grocery not found!");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID!");
                    }

                    break;

                case 5:

                    System.out.println("\nEXPIRY REPORT");

                    for (GroceryItem item : manager.getAllItems()) {

                        System.out.println(
                                item.getName() + " : "
                                        + expiryChecker.checkExpiry(item)
                        );
                    }

                    break;

                case 6:

                    System.out.println("\nLOW STOCK REPORT");

                    for (GroceryItem item : manager.getAllItems()) {
                        stockManager.checkStock(item);
                    }

                    break;

                case 7:

                    running = false;
                    System.out.println("Thank you for using SafeShelf!");
                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }
        }

        scanner.close();
    }
}
