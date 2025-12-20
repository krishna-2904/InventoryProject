// Represents a perishable product in the inventory
// Inherits from the base Product class and adds an expiry date
public class PerishableProduct extends Product {

    private String expiryDate; // Expiry date of the perishable product

    // Constructor to create a perishable product
    // Parameters:
    // id         - Unique identifier for the product
    // name       - Name of the product
    // price      - Price of the product
    // quantity   - Quantity available in inventory
    // expiryDate - Expiration date of the product
    public PerishableProduct(int id, String name, double price, int quantity, String expiryDate) {
        super(id, name, price, quantity, "Perishable"); // Call the base class constructor
        this.expiryDate = expiryDate;
    }

    // Getter for expiry date
    public String getExpiryDate() { return expiryDate; }

    // Setter for expiry date
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
}
