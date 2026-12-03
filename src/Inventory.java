import java.util.ArrayList;

// holds all the products and does the actual work on them
//
// this is just the skeleton so everyone knows what methods exist and can
// work on their part separately. fill in the TODOs + the Big-O for your methods.
public class Inventory {

    // TODO: still need to decide as a group what to store products in.
    // options so far: ArrayList (simple), HashMap by id (fast lookup),
    // maybe a second map for category. whoever picks it, add the field here.

    public Inventory() {
        // TODO: init the data structure(s)
    }

    // ---------- add / remove ----------

    // adds a product, returns false if the id is already taken
    // Big-O: TODO
    public boolean addProduct(Product p) {
        // TODO
        return false;
    }

    // removes by id, returns false if it wasn't found
    // Big-O: TODO
    public boolean removeProduct(String id) {
        // TODO
        return false;
    }

    // ---------- search ----------

    // returns null if there's no product with that id
    // Big-O: TODO
    public Product searchById(String id) {
        // TODO
        return null;
    }

    // name match should probably be partial + not case sensitive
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

    // ---------- sell / restock ----------

    // takes amount out of stock. return false if id doesn't exist,
    // amount is <= 0, or there isn't enough in stock
    // Big-O: TODO
    public boolean sellProduct(String id, int amount) {
        // TODO
        return false;
    }

    // adds amount to stock. return false if id doesn't exist or amount <= 0
    // Big-O: TODO
    public boolean restockProduct(String id, int amount) {
        // TODO
        return false;
    }

    // ---------- viewing ----------

    // everything with quantity > 0
    // Big-O: TODO
    public ArrayList<Product> getInStockProducts() {
        // TODO
        return new ArrayList<Product>();
    }

    // total number of products in the inventory
    // Big-O: TODO
    public int size() {
        // TODO
        return 0;
    }

    // ---------- admin ----------

    // TODO: pick the real password before we submit (prof needs to be told what it is)
    private static final String ADMIN_PASSWORD = "changeme";

    public boolean checkAdminPassword(String attempt) {
        return ADMIN_PASSWORD.equals(attempt);
    }

    // fixes typos in categories from the data file. admin only, so this
    // should refuse if the password is wrong. returns false if it fails
    // Big-O: TODO
    public boolean changeCategory(String password, String id, String newCategory) {
        // TODO
        return false;
    }

    // ---------- file i/o ----------
    // has to use the EXACT same format as the provided data file (UTF-8).
    // TODO: check the format against data/inventory.txt once we have it

    // returns how many products got loaded, or -1 if the file couldn't be read
    // Big-O: TODO
    public int loadFromFile(String fileName) {
        // TODO
        return -1;
    }

    // returns false if writing failed
    // Big-O: TODO
    public boolean saveToFile(String fileName) {
        // TODO
        return false;
    }
}
