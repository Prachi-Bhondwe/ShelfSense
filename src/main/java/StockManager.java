
import java.util.List;
import java.util.stream.Collectors;

// CONCEPT 1: CLASS AND OBJECT
// StockManager manages stock-related operations in ShelfSense.

public class StockManager implements StockOperations {

    // CONCEPT 2: STOCK IN METHOD
    // Adds quantity to the existing product stock.

    public void stockIn(Product product, double quantity) {

        // CONCEPT 3: EXCEPTION HANDLING
        // Validate product and quantity.

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Stock quantity must be greater than zero."
            );
        }

        // CONCEPT 4: OPERATORS
        // Addition operator increases the stock.

        product.setQuantity(product.getQuantity() + quantity);

        System.out.println("Stock Added Successfully!");
        System.out.println("Updated Quantity: " + product.getQuantity());
    }

    // CONCEPT 5: STOCK OUT METHOD
    // Removes quantity from existing stock.

    public void stockOut(Product product, double quantity) {

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Stock quantity must be greater than zero."
            );
        }

        // CONCEPT 6: IF-ELSE
        // Checks whether sufficient stock is available.

        if (quantity > product.getQuantity()) {

            System.out.println("Insufficient Stock!");
            return;

        } else {

            // Subtraction operator reduces stock.

            product.setQuantity(product.getQuantity() - quantity);

            System.out.println("Stock Removed Successfully!");
            System.out.println("Remaining Quantity: " + product.getQuantity());
        }
    }

    // CONCEPT 7: LOW STOCK ALERT
    // Checks stock of one product.

    public void checkLowStock(Product product) {

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (product.isLowStock()) {

            System.out.println(
                    "LOW STOCK ALERT: " + product.getProductName()
            );

        } else {

            System.out.println(
                    product.getProductName() + " stock is sufficient."
            );
        }
    }

    // CONCEPT 8: LOOPS
    // Checks low stock for every product.

    public void checkAllLowStock(ProductManager manager) {

        if (manager == null) {
            throw new IllegalArgumentException("Manager cannot be null.");
        }

        for (Product product : manager.getProducts()) {
            checkLowStock(product);
        }
    }

    // CONCEPT 9: STREAM API AND LAMBDA
    // Filters all products with low stock.

    public List<Product> getLowStockProducts(ProductManager manager) {

        return manager.getProducts()
                .stream()
                .filter(product -> product.isLowStock())
                .collect(Collectors.toList());
    }

    // CONCEPT 10: LAMBDA EXPRESSION
    // Displays all low-stock products using forEach.

    public void displayLowStockProducts(ProductManager manager) {

        getLowStockProducts(manager)
                .forEach(product ->
                        System.out.println(
                                "Low Stock: " + product.getProductName()
                        )
                );
    }
}
