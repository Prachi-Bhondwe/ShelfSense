
import java.util.List;
import java.util.stream.Collectors;
import java.sql.SQLException;

// StockManager handles all stock-related operations.
// It connects Java stock operations with the MySQL database.
public class StockManager implements StockOperations {

    // ProductDAO is responsible for communicating with MySQL.
    private final ProductDAO productDAO = new ProductDAO();

    // STOCK IN: Adds new stock to the database.
    @Override
    public void stockIn(Product product, double quantity) {

        // Check whether the product exists.
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        // Stock quantity must be positive.
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        try {
            // Save the new stock batch in MySQL.
            productDAO.stockIn(product, quantity);

            // Update the quantity in the local Java object.
            product.setQuantity(product.getQuantity() + quantity);

            System.out.println("Stock added successfully!");

        } catch (SQLException e) {
            // Display database error if stock cannot be added.
            System.out.println("Error while adding stock: " + e.getMessage());
        }
    }

    // STOCK OUT: Removes stock from the database.
    @Override
    public void stockOut(Product product, double quantity) {

        // Check whether the product exists.
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        // Stock quantity must be positive.
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        try {
            // Remove stock from MySQL using ProductDAO.
            productDAO.stockOut(product, quantity);

            // Update the quantity in the local Java object.
            product.setQuantity(product.getQuantity() - quantity);

            System.out.println("Stock removed successfully!");

        } catch (SQLException e) {
            // Display database error if stock cannot be removed.
            System.out.println("Error while removing stock: " + e.getMessage());
        }
    }

    // Checks whether a product has reached its minimum stock level.
    public boolean checkLowStock(Product product) {

        if (product == null) {
            return false;
        }

        return product.isLowStock();
    }

    // Checks low-stock status for all products.
    public void checkAllLowStock(ProductManager productManager) {

        List<Product> products = productManager.getProducts();

        boolean found = false;

        for (Product product : products) {

            // Display products whose stock is low.
            if (checkLowStock(product)) {

                found = true;

                System.out.println(
                        "LOW STOCK ALERT: " + product.getProductName()
                );
            }
        }

        if (!found) {
            System.out.println("No low-stock products found.");
        }
    }

    // Returns a list containing only low-stock products.
    public List<Product> getLowStockProducts(ProductManager productManager) {

        return productManager.getProducts()
                .stream()
                .filter(Product::isLowStock)
                .collect(Collectors.toList());
    }

    // Displays all products having low stock.
    public void displayLowStockProducts(ProductManager productManager) {

        List<Product> lowStockProducts = getLowStockProducts(productManager);

        if (lowStockProducts.isEmpty()) {
            System.out.println("No low-stock products found.");
            return;
        }

        // Display each low-stock product.
        lowStockProducts.forEach(Product::displayProduct);
    }
}
