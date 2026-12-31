
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.stream.Collectors;

public class ProductManager {

    // CONCEPT 1: COLLECTIONS
    // ArrayList stores multiple Product objects dynamically.

    // CONCEPT 2: GENERICS
    // <Product> ensures that only Product objects are stored.

    private ArrayList<Product> products = new ArrayList<>();

    // CONCEPT 3: METHODS AND OBJECTS
    // Adds a new Product object to the collection.

    public void addProduct(Product product) {

        // CONCEPT 4: EXCEPTION HANDLING
        // Validate null input before processing.

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        try {

            if (findById(product.getProductId()) != null) {
                System.out.println("Product ID already exists!");
                return;
            }

            products.add(product);
            System.out.println("Product Added Successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // CONCEPT 5: LOOPS
    // Enhanced for loop visits every Product object.

    public void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("No Products Available!");
            return;
        }

        for (Product product : products) {
            product.displayProduct();
        }
    }

    // CONCEPT 6: METHODS AND IF-ELSE
    // Finds a product using its unique ID.

    public Product findById(int id) {

        for (Product product : products) {

            if (product.getProductId() == id) {
                return product;
            }
        }

        return null;
    }

    // CONCEPT 7: STREAM API AND LAMBDA
    // Filters products based on their names.

    public List<Product> searchByName(String name) {

        return products.stream()

                .filter(product ->
                        product.getProductName()
                                .toLowerCase()
                                .contains(name.toLowerCase()))

                .collect(Collectors.toList());
    }

    // CONCEPT 8: STREAM API
    // Returns all products having low stock.

    public List<Product> getLowStockProducts() {

        return products.stream()

                .filter(Product::isLowStock)

                .collect(Collectors.toList());
    }

    // CONCEPT 9: LAMBDA
    // Sorts products by price.

    public List<Product> sortProductsByPrice() {

        return products.stream()

                .sorted((p1, p2) ->
                        Double.compare(p1.getPrice(), p2.getPrice()))

                .collect(Collectors.toList());
    }

    // CONCEPT 10: SEARCH PRODUCT
    // Searches a product using its ID.

    public void searchProduct(int id) {

        Product product = findById(id);

        if (product != null) {
            product.displayProduct();
        } else {
            System.out.println("Product Not Found!");
        }
    }

    // CONCEPT 11: UPDATE PRODUCT
    // Updates the product name and price.

    public void updateProduct(int id, String name, double price) {

        Product product = findById(id);

        if (product != null) {

            product.setProductName(name);
            product.setPrice(price);

            System.out.println("Product Updated Successfully!");

        } else {
            System.out.println("Product Not Found!");
        }
    }

    // CONCEPT 12: DELETE PRODUCT
    // Removes a product from the ArrayList.

    public void deleteProduct(int id) {

        Product product = findById(id);

        if (product != null) {

            products.remove(product);
            System.out.println("Product Deleted Successfully!");

        } else {
            System.out.println("Product Not Found!");
        }
    }

    // CONCEPT 13: COLLECTIONS
    // Returns an unmodifiable view of the product list.
    // External classes cannot directly modify this list.

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }
    // CONCEPT: Method Overriding
// CONCEPT: Polymorphism
// @Override
    public String getItemType() {
        return "Grocery Product";
    }
}
