

// CONCEPT: Abstraction
// CONCEPT: Inheritance

public abstract class InventoryItem {

    private int productId;
    private String productName;

    // CONCEPT: Constructor
    public InventoryItem(int productId, String productName) {
        this.productId = productId;
        this.productName = productName;
    }

    // CONCEPT: Encapsulation
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    // CONCEPT: Abstraction
    public abstract String getItemType();

    // CONCEPT: Polymorphism support
    public void displayBasicInfo() {
        System.out.println("ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.println("Type: " + getItemType());
    }
}
