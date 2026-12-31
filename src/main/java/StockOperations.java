// CONCEPT: Abstraction using Interface

public interface StockOperations {

    void stockIn(Product product, double quantity);

    void stockOut(Product product, double quantity);
}