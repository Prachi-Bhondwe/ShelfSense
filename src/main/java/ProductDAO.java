
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class ProductDAO {

    private static final String DEMO_EMAIL = "demo@shelfsense.com";

    private int getUserId(Connection connection) throws SQLException {

        String sql = "SELECT user_id FROM users WHERE email = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, DEMO_EMAIL);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("user_id");
                }
            }
        }

        throw new SQLException("User not found in database.");
    }

    private int getOrCreateCategoryId(
            Connection connection, String category) throws SQLException {

        String sql = "SELECT category_id FROM categories WHERE LOWER(category_name) = LOWER(?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, category);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("category_id");
                }
            }
        }

        String insertSQL = "INSERT INTO categories(category_name) VALUES (?)";

        try (PreparedStatement ps = connection.prepareStatement(
                insertSQL, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, category);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        throw new SQLException("Unable to create category.");
    }

    // ADD PRODUCT
    public int addProduct(Product product) throws SQLException {

        String sql = "INSERT INTO products " +
                "(user_id, category_id, product_name, unit, minimum_stock) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                int userId = getUserId(connection);

                int categoryId = getOrCreateCategoryId(
                        connection, product.getCategory());

                int productId;

                try (PreparedStatement ps = connection.prepareStatement(
                        sql, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, userId);
                    ps.setInt(2, categoryId);
                    ps.setString(3, product.getProductName());
                    ps.setString(4, product.getUnit());
                    ps.setInt(5, product.getMinimumStock());

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (!rs.next()) {
                            throw new SQLException("Product ID not generated.");
                        }

                        productId = rs.getInt(1);
                    }
                }

                String batchSQL = "INSERT INTO product_batches " +
                        "(product_id, quantity, expiry_date, unit_cost) " +
                        "VALUES (?, ?, ?, ?)";

                try (PreparedStatement ps =
                             connection.prepareStatement(batchSQL)) {

                    ps.setInt(1, productId);
                    ps.setDouble(2, product.getQuantity());

                    if (product.getExpiryDate() == null) {
                        ps.setNull(3, Types.DATE);
                    } else {
                        ps.setDate(3, Date.valueOf(product.getExpiryDate()));
                    }

                    ps.setDouble(4, product.getPrice());

                    ps.executeUpdate();
                }

                connection.commit();

                return productId;

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }
        }
    }

    // DISPLAY ALL PRODUCTS
    public List<Product> getAllProducts() throws SQLException {

        List<Product> products = new ArrayList<>();

        String sql = """
                SELECT p.product_id,
                       p.product_name,
                       COALESCE(c.category_name, 'Uncategorized') AS category,
                       COALESCE(SUM(pb.quantity), 0) AS quantity,
                       p.unit,
                       COALESCE(
                           SUM(pb.quantity * pb.unit_cost) /
                           NULLIF(SUM(pb.quantity), 0), 0
                       ) AS price,
                       p.minimum_stock,
                       MIN(pb.expiry_date) AS expiry_date
                FROM products p
                LEFT JOIN categories c
                    ON p.category_id = c.category_id
                LEFT JOIN product_batches pb
                    ON p.product_id = pb.product_id
                WHERE p.user_id = ?
                GROUP BY p.product_id, p.product_name,
                         c.category_name, p.unit, p.minimum_stock
                """;

        try (Connection connection = DBConnection.getConnection()) {

            int userId = getUserId(connection);

            try (PreparedStatement ps = connection.prepareStatement(sql)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        java.sql.Date expiry = rs.getDate("expiry_date");

                        LocalDate expiryDate = expiry == null
                                ? null : expiry.toLocalDate();

                        Product product = new Product(
                                rs.getInt("product_id"),
                                rs.getString("product_name"),
                                rs.getString("category"),
                                rs.getDouble("quantity"),
                                rs.getString("unit"),
                                rs.getDouble("price"),
                                rs.getInt("minimum_stock"),
                                expiryDate
                        );

                        products.add(product);
                    }
                }
            }
        }

        return products;
    }

    // UPDATE PRODUCT
    public boolean updateProduct(
            int productId, String newName, double newPrice)
            throws SQLException {

        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                int userId = getUserId(connection);

                String sql = "UPDATE products SET product_name = ? " +
                        "WHERE product_id = ? AND user_id = ?";

                int rows;

                try (PreparedStatement ps = connection.prepareStatement(sql)) {

                    ps.setString(1, newName);
                    ps.setInt(2, productId);
                    ps.setInt(3, userId);

                    rows = ps.executeUpdate();
                }

                if (rows == 0) {
                    connection.rollback();
                    return false;
                }

                String batchSQL =
                        "UPDATE product_batches SET unit_cost = ? WHERE product_id = ?";

                try (PreparedStatement ps =
                             connection.prepareStatement(batchSQL)) {

                    ps.setDouble(1, newPrice);
                    ps.setInt(2, productId);
                    ps.executeUpdate();
                }

                connection.commit();
                return true;

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }
        }
    }

    // DELETE PRODUCT
    public boolean deleteProduct(int productId) throws SQLException {

        String sql = "DELETE FROM products WHERE product_id = ? AND user_id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            int userId = getUserId(connection);

            try (PreparedStatement ps = connection.prepareStatement(sql)) {

                ps.setInt(1, productId);
                ps.setInt(2, userId);

                return ps.executeUpdate() > 0;
            }
        }
    }

    // ADD CODE: STOCK IN - Save new stock batch in MySQL
    public void stockIn(Product product, double quantity) throws SQLException {

        if (product == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid product or quantity.");
        }

        String sql = "INSERT INTO product_batches " +
                "(product_id, quantity, expiry_date, unit_cost) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                int batchId;

                try (PreparedStatement ps = connection.prepareStatement(
                        sql, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, product.getProductId());
                    ps.setDouble(2, quantity);

                    if (product.getExpiryDate() == null) {
                        ps.setNull(3, Types.DATE);
                    } else {
                        ps.setDate(3, Date.valueOf(product.getExpiryDate()));
                    }

                    ps.setDouble(4, product.getPrice());
                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) {
                            throw new SQLException("Batch ID not generated.");
                        }
                        batchId = rs.getInt(1);
                    }
                }

                String movementSQL =
                        "INSERT INTO stock_movements " +
                                "(batch_id, movement_type, quantity, reason) " +
                                "VALUES (?, 'IN', ?, 'Stock added')";

                try (PreparedStatement ps =
                             connection.prepareStatement(movementSQL)) {

                    ps.setInt(1, batchId);
                    ps.setDouble(2, quantity);
                    ps.executeUpdate();
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }


    // ADD CODE: STOCK OUT - Reduce stock from existing batches
    public void stockOut(Product product, double quantity) throws SQLException {

        if (product == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid product or quantity.");
        }

        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                List<Integer> batchIds = new ArrayList<>();
                List<Double> batchQuantities = new ArrayList<>();
                double totalStock = 0;

                String selectSQL =
                        "SELECT batch_id, quantity FROM product_batches " +
                                "WHERE product_id = ? AND quantity > 0 " +
                                "ORDER BY expiry_date ASC, purchase_date ASC, batch_id ASC " +
                                "FOR UPDATE";

                try (PreparedStatement ps =
                             connection.prepareStatement(selectSQL)) {

                    ps.setInt(1, product.getProductId());

                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            batchIds.add(rs.getInt("batch_id"));
                            double available = rs.getDouble("quantity");
                            batchQuantities.add(available);
                            totalStock += available;
                        }
                    }
                }

                if (totalStock < quantity) {
                    throw new SQLException("Insufficient stock in database.");
                }

                double remaining = quantity;

                for (int i = 0; i < batchIds.size() && remaining > 0.000001; i++) {

                    double available = batchQuantities.get(i);
                    double used = Math.min(available, remaining);

                    String updateSQL =
                            "UPDATE product_batches " +
                                    "SET quantity = quantity - ? WHERE batch_id = ?";

                    try (PreparedStatement ps =
                                 connection.prepareStatement(updateSQL)) {

                        ps.setDouble(1, used);
                        ps.setInt(2, batchIds.get(i));
                        ps.executeUpdate();
                    }

                    String movementSQL =
                            "INSERT INTO stock_movements " +
                                    "(batch_id, movement_type, quantity, reason) " +
                                    "VALUES (?, 'OUT', ?, 'Stock removed')";

                    try (PreparedStatement ps =
                                 connection.prepareStatement(movementSQL)) {

                        ps.setInt(1, batchIds.get(i));
                        ps.setDouble(2, used);
                        ps.executeUpdate();
                    }

                    remaining -= used;
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

}
