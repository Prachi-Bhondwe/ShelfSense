
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

// CONCEPT 1: CLASS AND OBJECT
// ExpiryManager handles product expiry-related operations.

public class ExpiryManager {

    // CONCEPT 2: METHODS AND LOCAL VARIABLES
    // Checks expiry status of a single product.

    public void checkExpiry(Product product) {

        // CONCEPT 3: EXCEPTION HANDLING
        // Prevents processing of a null product.

        if (product == null) {
            throw new IllegalArgumentException(
                    "Product cannot be null."
            );
        }

        // CONCEPT 4: DATA TYPES AND VARIABLES
        // LocalDate stores the current date.

        LocalDate today = LocalDate.now();

        // CONCEPT 5: IF-ELSE
        // Checks whether expiry date is available.

        if (product.getExpiryDate() == null) {

            System.out.println(
                    product.getProductName()
                            + " : Expiry Date Not Available"
            );

            return;
        }

        // CONCEPT 6: OPERATORS AND CONDITIONAL STATEMENTS
        // Compares expiry date with today's date.

        if (product.getExpiryDate().isBefore(today)) {

            System.out.println(
                    "EXPIRED: " + product.getProductName()
            );

        } else if (product.getExpiryDate().isEqual(today)) {

            System.out.println(
                    "EXPIRING TODAY: " + product.getProductName()
            );

        } else if (!product.getExpiryDate()
                .isAfter(today.plusDays(7))) {

            System.out.println(
                    "EXPIRING SOON: " + product.getProductName()
            );

        } else {

            System.out.println(
                    "SAFE: " + product.getProductName()
            );
        }
    }

    // CONCEPT 7: LOOPS
    // Checks expiry status of all products.

    public void checkAllExpiry(ProductManager manager) {

        if (manager == null) {
            throw new IllegalArgumentException(
                    "ProductManager cannot be null."
            );
        }

        for (Product product : manager.getProducts()) {
            checkExpiry(product);
        }
    }

    // CONCEPT 8: STREAM API AND LAMBDA
    // Returns products that are already expired.

    public List<Product> getExpiredProducts(ProductManager manager) {

        return manager.getProducts()
                .stream()
                .filter(product ->
                        product.getExpiryDate() != null
                                && product.getExpiryDate().isBefore(LocalDate.now()))
                .collect(Collectors.toList());
    }

    // CONCEPT 9: STREAM API AND LAMBDA
    // Returns products expiring within the next 7 days.

    public List<Product> getExpiringSoonProducts(ProductManager manager) {

        LocalDate today = LocalDate.now();
        LocalDate lastDate = today.plusDays(7);

        return manager.getProducts()
                .stream()
                .filter(product ->
                        product.getExpiryDate() != null
                                && !product.getExpiryDate().isBefore(today)
                                && !product.getExpiryDate().isAfter(lastDate))
                .collect(Collectors.toList());
    }

    // CONCEPT 10: LAMBDA EXPRESSION
    // Displays all expired products.

    public void displayExpiredProducts(ProductManager manager) {

        getExpiredProducts(manager)
                .forEach(product ->
                        System.out.println(
                                "Expired Product: "
                                        + product.getProductName()
                        )
                );
    }
}
