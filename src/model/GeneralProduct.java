// Represents a general product in the inventory.
// Inherits from the base Product class.
public class GeneralProduct extends Product {

    // Constructor to create a general product
    // Parameters:
    // id       - Unique identifier for the product
    // name     - Name of the product
    // price    - Price of the product
    // quantity - Quantity available in inventory
    public GeneralProduct(int id, String name, double price, int quantity) {
        super(id, name, price, quantity, "General"); // Call the base class constructor
    }
}
