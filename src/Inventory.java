/*
 * Add/remove contribution: Aahan Sharma, student ID 1050330
 * Date: December 3, 2026
 * Stores products by  unique, case sensitive IDs. when addding a product
 * it checks its details and rejects duplicate IDs. Removing uses the ID,
 * and size reports how many different products are stored, including
 * products with no stock. Wrong additions print a specific reason
 * and return false without changing the inventory.
 */
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.InvalidPathException;
import java.nio.file.StandardCopyOption;

public class Inventory {

    // ids give us a quick lookup, and insertion order keeps the output predictable
    // teammates can use products.get(id) and products.values()
    private final LinkedHashMap<String, Product> products;

    private String adminPassword = "admin76";

    // Empty inventory: O(1) time and space.
    public Inventory() {
        products = new LinkedHashMap<String, Product>();
    }

    // This returns false if details are invalid or the id already exists
    // big o: expected O(1) in product count
    // checking the text takes O(c), where c is its total character count
    public boolean addProduct(Product p) {
        if (p == null) {
            System.out.println("Cannot add a null product.");
            return false;
        }
        if (!validField(p.getId(), "Product ID")) {
            return false;
        }
        if (!p.getId().equals(p.getId().trim())) {
            System.out.println("Remove spaces before or after the ID.");
            return false;
        }
        if (!validField(p.getName(), "Product name")) {
            return false;
        }
        if (!validField(p.getCategory(), "Category")) {
            return false;
        }
        if (!Double.isFinite(p.getPrice()) || p.getPrice() < 0) {
            System.out.println("Price must be a finite number, 0 or more.");
            return false;
        }
        if (p.getQuantity() < 0) {
            System.out.println("Quantity must be a whole number, 0 or more.");
            return false;
        }
        if (products.containsKey(p.getId())) {
            System.out.println("ID " + p.getId()
                    + " already exists. Use a different ID.");
            return false;
        }
        products.put(p.getId(), p);
        return true;
    }

    // This keepss text compatible with the one product per line file format
    // big o: O(c), where c is the field's character count
    private boolean validField(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            System.out.println(fieldName + " cannot be blank.");
            return false;
        }
        if (value.contains("|") || value.contains("\n")
                || value.contains("\r")) {
            System.out.println(fieldName
                    + " cannot contain | or a line break.");
            return false;
        }
        return true;
    }

    // false if id is null or not found; match the exact id used when added
    // big o: expected O(1) in product count; hashing an id takes O(k)
    // k is the number of characters in the id
    public boolean removeProduct(String id) {
        if (id == null) {
            return false;
        }
        return products.remove(id) != null;
    }

    // null if not found
    // Expected O(k + 1), where k is the ID length; O(1) extra space.
    public Product searchById(String id) {
        return products.get(id);
    }

    // Case-insensitive partial name match; blank queries match nothing.
    // O(q + n * (L * q + L)) time, O(q + L + r) extra space.
    // q = query length, L = longest name, r = results, n = products.
    public ArrayList<Product> searchByName(String name) {
        ArrayList<Product> matches = new ArrayList<Product>();
        if (name == null || name.trim().isEmpty()) {
            return matches;
        }
        String query = name.trim().toLowerCase(Locale.ROOT);
        for (Product p : products.values()) {
            if (p.getName().toLowerCase(Locale.ROOT).contains(query)) {
                matches.add(p);
            }
        }
        return matches;
    }

    // Case-insensitive whole category match, ignoring surrounding spaces.
    // O(q + n * L) time; O(q + L + r) extra space for text and results.
    // q = query length, L = longest category, r = results, n = products.
    public ArrayList<Product> searchByCategory(String category) {
        ArrayList<Product> matches = new ArrayList<Product>();
        if (category == null || category.trim().isEmpty()) {
            return matches;
        }
        String query = category.trim();
        for (Product p : products.values()) {
            if (p.getCategory().trim().equalsIgnoreCase(query)) {
                matches.add(p);
            }
        }
        return matches;
    }


 //Sell/Restock/Admin contribution: Andy Vo; Student ID:1181975
 //Date: December 4, 2026
 //This part of the program: sell lowers the stock of a product by the amount given, 
 //and restock raises it. It will reject a bad ID or an amount that is 0 or less, and sell also rejects
 // an amount larger than the stock. A product that sells out stays in the
 //inventory with a quantity of 0. The stock list only has products with
 //a quantity above 0, and changing a category needs the admin password and
 //a valid ID. Wrong attempts print a specific reason and return false
 //without changing the inventory.


    //This will be false if bad id, bad amount or not enough stock
    //Big O is to be expected to be O(1) in Product count and Hashing an ID takes O(k)
    //where k is the number of characters in the ID. 
    public boolean sellProduct(String id, int amount) {
        if (id == null) {
            System.out.println("Cannot sell without an ID.");
            return false;
        }
        
        if (amount <= 0) {
            System.out.println("Amount to sell must be more than 0.");
            return false;
        }
        
        Product p = products.get(id);
        
        if (p == null) {
            System.out.println("ID " + id + " was not found.");
            return false;
        }
        
        if (p.getQuantity() < amount) {
            System.out.println("Not enough stock. Only " + p.getQuantity()
                    + " left of " + p.getName() + ".");
            return false;
        }
        
        p.setQuantity(p.getQuantity() - amount);
        
        return true;
    }


    //This will be false if the ID or the amount is bad. 
    //Big O is expected to be O(1) in product count; hashing an ID takes O(k)
    //where k is the number of characters in the ID.
    public boolean restockProduct(String id, int amount) {
        
        if (id == null) {
            System.out.println("Cannot restock without an ID.");
            return false;
        }
        
        if (amount <= 0) {
            System.out.println("Amount to restock must be greater than 0.");
            return false;
        }
        
        Product p = products.get(id);
        
        if (p == null) {
            System.out.println("ID " + id + " was not found.");
            return false;
        }
        
        if (amount > Integer.MAX_VALUE - p.getQuantity()) {
            System.out.println("Restock would exceed the quantity limit.");
            return false;
        }
        p.setQuantity(p.getQuantity() + amount);
        
        return true;
    }

    

    //This returns a list of the products with a quantity more than 0.
    //Big O: O(n), where n is the number of products, since each one is checked once.
    public ArrayList<Product> getInStockProducts() {
        ArrayList<Product> inStock = new ArrayList<Product>();
        
        for (Product p : products.values()) {
            if (p.getQuantity() > 0) {
                inStock.add(p);
            }
        }
        
        return inStock;
    }

    // count different products, not the sum of their stock quantities
    // big o: O(1)
    public int size() {
        return products.size();
    }

    //This is for admin use only. This is for correcting the typos in the data file. 
    //This will be false if the password or bad ID
    //Big O: expected O(1) in product count; hashing an id takes O(k)
    //Checking the new category takes O(c), and c represnts the character count.    
    public boolean changeCategory(String password, String id, String newCategory) {
        if (!adminPassword.equals(password)) {
            System.out.println("Incorrect Admin password.");
            return false;    
        }
        
        if (id == null) {
            System.out.println("Cannot change a category without an ID.");
            return false;   
        }
        
        if (!validField(newCategory, "Category")) {
            return false;
        }
       
        Product p = products.get(id);

        if (p == null) {
            System.out.println("ID " + id + " was not found.");
            return false;
        }
        
        
        p.setCategory(newCategory);
        
        return true;
    }

    
    // file format is id|name|category|price|quantity one product per line
    // returns how many got loaded or -1 if file cant be read
    // Replaces inventory only after every line passes validation.
    // Expected O(B + n) time, O(B + n) extra space, B = file characters.
    public int loadFromFile(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            System.out.println("File name cannot be blank.");
            return -1;
        }
        Inventory loaded = new Inventory();
        int lineNumber = 0;
        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(fileName), StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            while (line != null) {
                lineNumber++;
                if (lineNumber == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                String[] fields = line.split("\\|", -1);
                if (fields.length != 5) {
                    throw new IllegalArgumentException("expected 5 fields");
                }
                Product p = new Product(fields[0], fields[1], fields[2],
                        Double.parseDouble(fields[3]),
                        Integer.parseInt(fields[4]));
                if (!loaded.addProduct(p)) {
                    throw new IllegalArgumentException("invalid product");
                }
                line = reader.readLine();
            }
        } catch (IOException | IllegalArgumentException | SecurityException e) {
            System.out.println("Could not load file at line " + lineNumber
                    + ": " + e.getMessage());
            return -1;
        }
        products.clear();
        products.putAll(loaded.products);
        return products.size();
    }

    // has to write the same format as the data file
    // Write a temporary file first so failed writes preserve the old file.
    // Expected O(B + n) time; O(n + L) extra space, L = longest record.
    public boolean saveToFile(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            System.out.println("File name cannot be blank.");
            return false;
        }
        Path temporary = null;
        try {
            Path target = Paths.get(fileName).toAbsolutePath();
            temporary = Files.createTempFile(target.getParent(),
                    "inventory-", ".tmp");
            try (BufferedWriter writer = Files.newBufferedWriter(
                    temporary, StandardCharsets.UTF_8)) {
                Inventory checked = new Inventory();
                for (Product p : products.values()) {
                    // Setters are public; check again before writing.
                    if (!checked.addProduct(p)) {
                        throw new IOException("invalid product in inventory");
                    }
                    writer.write(p.getId() + "|" + p.getName() + "|"
                            + p.getCategory() + "|" + p.getPrice() + "|"
                            + p.getQuantity());
                    writer.newLine();
                }
            }
            Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException | InvalidPathException | SecurityException e) {
            System.out.println("Could not save file: " + e.getMessage());
            return false;
        } finally {
            if (temporary != null) {
                try {
                    Files.deleteIfExists(temporary);
                } catch (IOException | SecurityException e) {
                    System.out.println("Could not remove temporary file.");
                }
            }
        }
    }
}
