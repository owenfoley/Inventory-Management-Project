import java.util.ArrayList;

public class Inventory {

    // what data structure should we use for the products?
    // arraylist is simplest but searching by id would be slow
    // hashmap with id as key is faster but name and category search still go through everything
    // need to decide this together

    private String adminPassword = "admin76";

    public Inventory() {
        // todo
    }

    // false if id already exists
    // big o: ?
    public boolean addProduct(Product p) {
        // todo
        return false;
    }

    // false if id not found
    // big o: ?
    public boolean removeProduct(String id) {
        // todo
        return false;
    }

    // null if not found
    // big o: ?
    public Product searchById(String id) {
        // todo
        return null;
    }

    // big o: ?
    public ArrayList<Product> searchByName(String name) {
        // todo
        return new ArrayList<Product>();
    }

    // big o: ?
    public ArrayList<Product> searchByCategory(String category) {
        // todo
        return new ArrayList<Product>();
    }

    // false if bad id, bad amount or not enough stock
    // big o: ?
    public boolean sellProduct(String id, int amount) {
        // todo
        return false;
    }

    // false if bad id or bad amount
    // big o: ?
    public boolean restockProduct(String id, int amount) {
        // todo
        return false;
    }

    // products with quantity more than 0
    // big o: ?
    public ArrayList<Product> getInStockProducts() {
        // todo
        return new ArrayList<Product>();
    }

    // big o: ?
    public int size() {
        // todo
        return 0;
    }

    // admin only, for fixing the typos in the data file
    // false if wrong password or bad id
    // big o: ?
    public boolean changeCategory(String password, String id, String newCategory) {
        // todo
        return false;
    }

    // file format is id|name|category|price|quantity one product per line
    // returns how many got loaded or -1 if file cant be read
    // big o: ?
    public int loadFromFile(String fileName) {
        // todo
        return -1;
    }

    // has to write the same format as the data file
    // big o: ?
    public boolean saveToFile(String fileName) {
        // todo
        return false;
    }
}
