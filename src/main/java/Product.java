
import java.time.LocalDate;

// CONCEPT 1: CLASS
// Product class represents a real-world product in ShelfSense.

public class Product extends InventoryItem {

    // CONCEPT 2: VARIABLES AND DATA TYPES
    // These variables store product information.

    // CONCEPT 3: ENCAPSULATION
    // Private variables protect product data from direct access.

    private int productId;
    private String productName;
    private String category;
    private double quantity;
    private String unit;
    private double price;
    private int minimumStock;
    private LocalDate expiryDate;

    // CONCEPT 4: CONSTRUCTOR
    // Constructor initializes a Product object.

    public Product(int productId, String productName,
                   String category, double quantity,
                   String unit, double price,
                   int minimumStock, LocalDate expiryDate) {
        super(productId, productName);

        // CONCEPT 5: THIS KEYWORD
        // 'this' refers to the current object.

        this.productId = productId;
        setProductName(productName);
        setCategory(category);
        setQuantity(quantity);
        this.unit = unit;
        setPrice(price);
        setMinimumStock(minimumStock);
        setExpiryDate(expiryDate);
    }

    // CONCEPT 6: GETTERS
    // Getters provide controlled access to private variables.

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getQuantity() {
        return quantity;
    }

    public String getUnit() {
        return unit;
    }

    public double getPrice() {
        return price;
    }

    public int getMinimumStock() {
        return minimumStock;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    // CONCEPT 7: SETTERS
    // Setters update data with basic validation.

    public void setProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.productName = productName.trim();
    }

    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty.");
        }
        this.category = category.trim();
    }

    public void setQuantity(double quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    public void setMinimumStock(int minimumStock) {
        if (minimumStock < 0) {
            throw new IllegalArgumentException("Minimum stock cannot be negative.");
        }
        this.minimumStock = minimumStock;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    // CONCEPT 8: METHODS
    // This method calculates the total value of available stock.

    public double calculateStockValue() {
        return quantity * price;
    }

    // CONCEPT 9: OPERATORS AND IF-ELSE
    // Checks whether the product has low stock.

    public boolean isLowStock() {
        if (quantity <= minimumStock) {
            return true;
        } else {
            return false;
        }
    }

    // CONCEPT 10: METHODS AND STRINGS
    // Creates a readable product description.

    public String getProductDescription() {
        return productName + " (" + category + ")";
    }

    // CONCEPT 11: OBJECT METHOD
    // Displays all product details.

    public void displayProduct() {

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Category: " + category);
        System.out.println("Quantity: " + quantity + " " + unit);
        System.out.println("Price: Rs. " + price);
        System.out.println("Minimum Stock: " + minimumStock);

        System.out.println("Stock Value: Rs. " + calculateStockValue());

        System.out.println("Low Stock: " + isLowStock());

        System.out.println("Expiry Date: "
                + (expiryDate == null ? "Not Provided" : expiryDate));

        System.out.println("--------------------------------");
    }
    @Override
    public String getItemType() {
        return "Product";
    }
}
