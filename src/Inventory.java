import java.util.ArrayList;

public class Inventory {

    // TODO: pick a data structure to hold the products

    private String adminPassword = "changeme"; // TODO: pick real password

    public Inventory() {
        // TODO
    }

    // returns false if the id is already used
    // Big-O: TODO
    public boolean addProduct(Product p) {
        // TODO
        return false;
    }

    // returns false if the id isn't found
    // Big-O: TODO
    public boolean removeProduct(String id) {
        // TODO
        return false;
    }

    // returns null if not found
    // Big-O: TODO
    public Product searchById(String id) {
        // TODO
        return null;
    }

    // Big-O: TODO
    public ArrayList<Product> searchByName(String name) {
        // TODO
        return new ArrayList<Product>();
    }

    // Big-O: TODO
    public ArrayList<Product> searchByCategory(String category) {
        // TODO
        return new ArrayList<Product>();
    }

    // returns false if bad id, bad amount, or not enough stock
    // Big-O: TODO
    public boolean sellProduct(String id, int amount) {
        // TODO
        return false;
    }

    // returns false if bad id or bad amount
    // Big-O: TODO
    public boolean restockProduct(String id, int amount) {
        // TODO
        return false;
    }

    // products with quantity > 0
    // Big-O: TODO
    public ArrayList<Product> getInStockProducts() {
        // TODO
        return new ArrayList<Product>();
    }

    // Big-O: TODO
    public int size() {
        // TODO
        return 0;
    }

    // admin only, returns false if wrong password or bad id
    // Big-O: TODO
    public boolean changeCategory(String password, String id, String newCategory) {
        // TODO
        return false;
    }

    // must use same format as the given data file
    // returns number loaded, or -1 if the file can't be read
    // Big-O: TODO
    public int loadFromFile(String fileName) {
        // TODO
        return -1;
    }

    // returns false if saving fails
    // Big-O: TODO
    public boolean saveToFile(String fileName) {
        // TODO
        return false;
    }
}
