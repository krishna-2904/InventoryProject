import java.util.List;

// Interface defining CRUD operations for products
// Implemented by ProductDAOImpl to interact with the database
public interface ProductDAO {

    // Adds a new product to the database
    // Parameter:
    // p - Product object to add
    void addProduct(Product p);

    // Updates an existing product in the database
    // Parameter:
    // p - Product object with updated information
    void updateProduct(Product p);

    // Deletes a product from the database by its ID
    // Parameter:
    // id - Unique identifier of the product to delete
    void deleteProduct(int id);

    // Retrieves a product from the database by its ID
    // Parameter:
    // id - Unique identifier of the product
    // Returns: Product object if found, otherwise null
    Product getProduct(int id);

    // Retrieves all products from the database
    // Returns: List of all Product objects
    List<Product> getAllProducts();
}
