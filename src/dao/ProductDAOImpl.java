import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Implements the ProductDAO interface
// Handles all database operations for products using SQLite
public class ProductDAOImpl implements ProductDAO {

    // Constructor ensures the products table exists
    public ProductDAOImpl() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            // SQL to create the products table if it does not exist
            String sql = "CREATE TABLE IF NOT EXISTS products (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT," +
                    "price REAL," +
                    "quantity INTEGER," +
                    "type TEXT," +
                    "expiryDate TEXT)";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace(); // Print any SQL errors
        }
    }

    // Add a new product to the database
    @Override
    public void addProduct(Product p) {
        String sql = "INSERT INTO products(name,price,quantity,type,expiryDate) VALUES(?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getQuantity());
            ps.setString(4, p.getType());
            // Set expiry date if product is perishable, else null
            if (p instanceof PerishableProduct) {
                ps.setString(5, ((PerishableProduct)p).getExpiryDate());
            } else {
                ps.setString(5, null);
            }
            ps.executeUpdate(); // Execute insertion
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update an existing product in the database
    @Override
    public void updateProduct(Product p) {
        String sql = "UPDATE products SET name=?, price=?, quantity=?, type=?, expiryDate=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getQuantity());
            ps.setString(4, p.getType());
            if (p instanceof PerishableProduct) {
                ps.setString(5, ((PerishableProduct)p).getExpiryDate());
            } else {
                ps.setString(5, null);
            }
            ps.setInt(6, p.getId()); // Set the product ID to identify which row to update
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete a product by its ID from the database
    @Override
    public void deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate(); // Execute deletion
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Retrieve a product from the database by its ID
    @Override
    public Product getProduct(int id) {
        String sql = "SELECT * FROM products WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String type = rs.getString("type");
                // Return a PerishableProduct or GeneralProduct based on type
                if ("Perishable".equals(type)) {
                    return new PerishableProduct(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getInt("quantity"),
                            rs.getString("expiryDate")
                    );
                } else {
                    return new GeneralProduct(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getInt("quantity")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Return null if not found
    }

    // Retrieve all products from the database
    @Override
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String type = rs.getString("type");
                // Add each product to the list as Perishable or General
                if ("Perishable".equals(type)) {
                    list.add(new PerishableProduct(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getInt("quantity"),
                            rs.getString("expiryDate")
                    ));
                } else {
                    list.add(new GeneralProduct(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getInt("quantity")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list; // Return the list of products
    }
}
