
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

// CONCEPT 1: CLASS AND OBJECTS
// Main class is the starting point of ShelfSense application.

public class Main {

    // CONCEPT 2: METHODS AND SCANNER
    // This method safely reads integer input from the user.

    public static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);
            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                // CONCEPT 3: EXCEPTION HANDLING
                System.out.println("Please enter a valid integer!");
            }
        }
    }

    // CONCEPT 4: METHODS AND DATA TYPES
    // Reads valid decimal numbers.

    public static double readDouble(Scanner sc, String message) {

        while (true) {

            System.out.print(message);
            String input = sc.nextLine();

            try {

                double value = Double.parseDouble(input);

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Enter a valid finite number!");

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
            }
        }
    }

    // CONCEPT 5: STRINGS
    // Reads text input from the user.

    public static String readString(Scanner sc, String message) {

        System.out.print(message);
        return sc.nextLine().trim();
    }

    // CONCEPT 6: EXCEPTION HANDLING
    // Reads expiry date in YYYY-MM-DD format.

    public static LocalDate readExpiryDate(Scanner sc) {

        while (true) {

            System.out.print("Enter Expiry Date (YYYY-MM-DD): ");

            String input = sc.nextLine().trim();

            try {

                return LocalDate.parse(input);

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Invalid date! Example: 2027-05-25"
                );
            }
        }
    }

    // CONCEPT 7: ARRAYS AND LOOPS
    // Stores menu options in a String array.

    public static void displayMenu() {

        String[] menuOptions = {
                "Add Product",
                "Display Products",
                "Search Product",
                "Update Product",
                "Delete Product",
                "Stock In",
                "Stock Out",
                "Low Stock Alert",
                "Expiry Alert",
                "Total Stock Value",
                "Exit"
        };

        System.out.println("\n===== SHELFSENSE =====");

        for (int i = 0; i < menuOptions.length; i++) {

            System.out.println(
                    (i + 1) + ". " + menuOptions[i]
            );
        }
    }

    // CONCEPT 8: BASIC RECURSION
    // Calculates total stock value recursively.
    // A recursive method calls itself.

    public static double calculateTotalStockValue(
            List<Product> products, int index) {

        // Base condition: Stop when all products are processed.

        if (index >= products.size()) {
            return 0;
        }

        // Current product stock value.

        double currentValue =
                products.get(index).calculateStockValue();

        // Recursive call for the next product.

        return currentValue +
                calculateTotalStockValue(products, index + 1);
    }

    // CONCEPT 9: MAIN METHOD
    // Execution of ShelfSense starts from main().

    public static void main(String[] args) {

        // CONCEPT 10: SCANNER
        // Takes input from the user.

        Scanner sc = new Scanner(System.in);

        // CONCEPT 11: OBJECT CREATION
        // Creating manager objects.

        ProductManager productManager = new ProductManager();

        StockManager stockManager = new StockManager();

        ExpiryManager expiryManager = new ExpiryManager();

        int choice;

        // CONCEPT 12: DO-WHILE LOOP
        // Menu runs repeatedly until user selects Exit.

        do {

            displayMenu();

            choice = readInt(sc, "Enter Your Choice: ");

            try {

                // CONCEPT 13: SWITCH
                // Executes operation based on user choice.

                switch (choice) {

                    // ADD PRODUCT

                    case 1: {

                        int id = readInt(sc, "Enter Product ID: ");

                        String name = readString(
                                sc, "Enter Product Name: "
                        );

                        String category = readString(
                                sc, "Enter Category: "
                        );

                        double quantity = readDouble(
                                sc, "Enter Quantity: "
                        );

                        String unit = readString(
                                sc, "Enter Unit: "
                        );

                        double price = readDouble(
                                sc, "Enter Price: "
                        );

                        int minimumStock = readInt(
                                sc, "Enter Minimum Stock: "
                        );

                        LocalDate expiry = readExpiryDate(sc);

                        // Creating Product object.

                        Product product = new Product(
                                id, name, category,
                                quantity, unit, price,
                                minimumStock, expiry
                        );

                        productManager.addProduct(product);

                        break;
                    }

                    // DISPLAY PRODUCTS

                    case 2: {

                        productManager.displayProducts();

                        break;
                    }

                    // SEARCH PRODUCT

                    case 3: {

                        int searchId = readInt(
                                sc, "Enter Product ID: "
                        );

                        productManager.searchProduct(searchId);

                        break;
                    }

                    // UPDATE PRODUCT

                    case 4: {

                        int updateId = readInt(
                                sc, "Enter Product ID: "
                        );

                        String newName = readString(
                                sc, "Enter New Name: "
                        );

                        double newPrice = readDouble(
                                sc, "Enter New Price: "
                        );

                        productManager.updateProduct(
                                updateId, newName, newPrice
                        );

                        break;
                    }

                    // DELETE PRODUCT

                    case 5: {

                        int deleteId = readInt(
                                sc, "Enter Product ID: "
                        );

                        productManager.deleteProduct(deleteId);

                        break;
                    }

                    // STOCK IN

                    case 6: {

                        int stockInId = readInt(
                                sc, "Enter Product ID: "
                        );

                        Product stockInProduct =
                                productManager.findById(stockInId);

                        if (stockInProduct != null) {

                            double stockInQuantity = readDouble(
                                    sc, "Enter Quantity: "
                            );

                            stockManager.stockIn(
                                    stockInProduct, stockInQuantity
                            );

                        } else {

                            System.out.println("Product Not Found!");
                        }

                        break;
                    }

                    // STOCK OUT

                    case 7: {

                        int stockOutId = readInt(
                                sc, "Enter Product ID: "
                        );

                        Product stockOutProduct =
                                productManager.findById(stockOutId);

                        if (stockOutProduct != null) {

                            double stockOutQuantity = readDouble(
                                    sc, "Enter Quantity: "
                            );

                            stockManager.stockOut(
                                    stockOutProduct, stockOutQuantity
                            );

                        } else {

                            System.out.println("Product Not Found!");
                        }

                        break;
                    }

                    // LOW STOCK ALERT

                    case 8: {

                        stockManager.checkAllLowStock(productManager);

                        break;
                    }

                    // EXPIRY ALERT

                    case 9: {

                        expiryManager.checkAllExpiry(productManager);

                        break;
                    }

                    // RECURSION: TOTAL STOCK VALUE

                    case 10: {

                        double totalValue =
                                calculateTotalStockValue(
                                        productManager.getProducts(), 0
                                );

                        System.out.println(
                                "Total Stock Value: Rs. " + totalValue
                        );

                        break;
                    }

                    // EXIT

                    case 11: {

                        System.out.println(
                                "Thank You for Using ShelfSense!"
                        );

                        break;
                    }

                    default: {

                        System.out.println("Invalid Choice!");

                    }
                }

            } catch (IllegalArgumentException e) {

                // Handles invalid product and stock-related arguments.

                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 11);

        // Closing Scanner.

        sc.close();
    }
}
