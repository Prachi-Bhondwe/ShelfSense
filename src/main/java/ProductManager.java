
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.stream.Collectors;
import java.sql.SQLException;

public class ProductManager {
    private final ProductDAO productDAO = new ProductDAO();

    // CONCEPT 1: COLLECTIONS
    // ArrayList stores multiple Product objects dynamically.

    // CONCEPT 2: GENERICS
    // <Product> ensures that only Product objects are stored.

    private ArrayList<Product> products = new ArrayList<>();

    // CONCEPT 3: METHODS AND OBJECTS
    // Adds a new Product object to the collection.


    public void addProduct(Product product) {

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        try {

            int generatedId = productDAO.addProduct(product);

            Product savedProduct = new Product(
                    generatedId,
                    product.getProductName(),
                    product.getCategory(),
                    product.getQuantity(),
                    product.getUnit(),
                    product.getPrice(),
                    product.getMinimumStock(),
                    product.getExpiryDate()
            );

            products.add(savedProduct);

            System.out.println("Product saved successfully in MySQL!");
            System.out.println("Generated Product ID: " + generatedId);

        } catch (SQLException e) {

            System.out.println("Unable to save product in database.");
            e.printStackTrace();
        }
    }


    // CONCEPT 5: LOOPS
    // Enhanced for loop visits every Product object.


    public void displayProducts() {

        try {

            products.clear();
            products.addAll(productDAO.getAllProducts());

            if (products.isEmpty()) {
                System.out.println("No products found in database.");
                return;
            }

            System.out.println("\n===== SHELFSENSE PRODUCTS =====");

            for (Product product : products) {
                product.displayProduct();
            }

        } catch (SQLException e) {

            System.out.println("Unable to display products from database.");
            e.printStackTrace();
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


    public void updateProduct(int id, String newName, double newPrice) {

        try {

            boolean updated = productDAO.updateProduct(id, newName, newPrice);

            if (updated) {

                Product product = findById(id);

                if (product != null) {
                    product.setProductName(newName);
                    product.setPrice(newPrice);
                }

                System.out.println("Product Updated Successfully in MySQL!");

            } else {
                System.out.println("Product not found in database.");
            }

        } catch (SQLException e) {
            System.out.println("Database Update Failed!");
            e.printStackTrace();
        }
    }


    // CONCEPT 12: DELETE PRODUCT
    // Removes a product from the ArrayList.


    public void deleteProduct(int id) {

        try {

            boolean deleted = productDAO.deleteProduct(id);

            if (deleted) {

                products.removeIf(product ->
                        product.getProductId() == id);

                System.out.println("Product Deleted Successfully from MySQL!");

            } else {
                System.out.println("Product not found in database.");
            }

        } catch (SQLException e) {
            System.out.println("Database Delete Failed!");
            e.printStackTrace();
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
