// Base class representing a product in the inventory
// Both GeneralProduct and PerishableProduct inherit from this class
public class Product {

    protected int id;        // Unique identifier for the product
    protected String name;   // Name of the product
    protected double price;  // Price of the product
    protected int quantity;  // Quantity available in inventory
    protected String type;   // Type of product ("General" or "Perishable")

    // Constructor to initialize a product
    // Parameters:
    // id       - Unique product ID
    // name     - Product name
    // price    - Product price
    // quantity - Product quantity
    // type     - Product type
    public Product(int id, String name, double price, int quantity, String type) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.type = type;
    }

    // Getter for product ID
    public int getId() { return id; }

    // Getter for product name
    public String getName() { return name; }

    // Getter for product price
    public double getPrice() { return price; }

    // Getter for product quantity
    public int getQuantity() { return quantity; }

    // Getter for product type
    public String getType() { return type; }

    // Setter for product name
    public void setName(String name) { this.name = name; }

    // Setter for product price
    public void setPrice(double price) { this.price = price; }

    // Setter for product quantity
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
