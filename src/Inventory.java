//imports on top for file management
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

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

public class Inventory {

    // ids give us a quick lookup, and insertion order keeps the output predictable
    // teammates can use products.get(id) and products.values()
    private final LinkedHashMap<String, Product> products;

    private String adminPassword = "admin76";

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

    /**
     * Anirudh Muralidharan, Student ID: 1180296
     * Date: December 6, 2026
     * The three methods search products below by three identifiers, ID, Name, and Category.
     * If any of these identifiers are null, a message is printed before returning null so that 
     * the user knows why the search functionality didn't work.
     * If there is no match, I also return null with a clear message saying no match
     * 
     */

    // return null if id not found or id is null
    // time complexity: O(1) time complexity because we are using a hashtable to retrieve a product by using it's ID
    // where ID is the key and Product is value
    public Product searchById(String id) {
        if (id == null) {
            System.out.println("Couldn't fetch a product with an ID that is empty");
            return null;
        }
        if (products.get(id) == null) {
            System.out.println("No match based on search identifier");
            return null;
        }
        return products.get(id);
        
    }
    // return empty list if not found or name is null
    // time complexity: O(n) time complexity because we are searching through the entire hash table for a match
    // where n is the size of elements in the hash table
    // space complexity: O(s) space complexity where s is the size of the matched_results ArrayList
    //
    public ArrayList<Product> searchByName(String name) {
        
        ArrayList<Product> matched_results = new ArrayList<Product>();
        
        if (name == null) {
            System.out.println("Can't search with a name that's empty...");
            System.out.println("Returning an empty list of matched results due to this");
            return matched_results;
        }
        
        for (Product product : products.values()) {
            if (product.getName().toLowerCase().equals(name.toLowerCase())) {
                matched_results.add(product);
            }
            
        }
        
        if (matched_results.size() == 0) {
            System.out.println("No matched results");
        }
        return matched_results;
    }

    // return empty list if not found or category is null
    // time complexity: O(n) time complexity because we are searching through the entire hash table for a match
    // where n is the size of elements in the hash table
    // space complexity: O(s) space complexity where s is the size of the matched_results ArrayList
    public ArrayList<Product> searchByCategory(String category) {
       
        ArrayList<Product> matched_results = new ArrayList<Product>();
        
        if (category == null) {
            System.out.println("Can't search with a category that's empty...");
            System.out.println("Returning an empty list of matched results due to this");
            return matched_results;
        }
        
        for (Product product : products.values()) {
            if (product.getCategory().toLowerCase().equals(category.toLowerCase())) {
                matched_results.add(product);
            }
            
        }
       
        if (matched_results.size() == 0) {
            System.out.println("No matched results");
        }
        return matched_results;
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

        // an int cant go past about 2.1 billion, so adding too much would wrap around to negative
        if (amount > Integer.MAX_VALUE - p.getQuantity()) {
            System.out.println("Can't restock that much, the quantity would be too big.");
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

    /**
     * Anirudh Muralidharan, Student ID: 1180296
     * Date: December 6, 2026
     * The two methods below managing loading data from files and writing data to files 
     */
    // file format is id|name|category|price|quantity one product per line
    // returns how many got loaded or -1 if file cant be read
    // big o: O(n) where n is the number of lines in the file
    public int loadFromFile(String fileName) {
        File inventory_file = new File(fileName);
        int product_count = 0;
        int skipped = 0;
        int line_number = 0;

        try {
            Scanner input = new Scanner(inventory_file, "UTF-8");

            while (input.hasNextLine()) {
                String line = input.nextLine();
                line_number++;
                String[] elements = line.split("\\|");

                try {
                    if (elements.length != 5) {
                        System.out.println("Line " + line_number + " is invalid, there must be 5 entries");
                    } else {
                        String id = elements[0];
                        String name = elements[1];
                        String category = elements[2];
                        double price = Double.parseDouble(elements[3]);
                        int quantity = Integer.parseInt(elements[4]);

                        Product product_to_add = new Product(id, name, category, price, quantity);

                        // skip ones we already have so loading twice doesnt print 200 errors
                        if (products.containsKey(id)) {
                            skipped++;
                        } else if (addProduct(product_to_add)) {
                            product_count++;
                        }
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Line " + line_number + ": price or quantity is not valid.");
                }
            }

            input.close();
            if (skipped > 0) {
                System.out.println("Skipped " + skipped + " products that were already in the inventory.");
            }
            return product_count;

        } catch (FileNotFoundException e) {
            System.out.println("Couldn't read file: " + e.getMessage());
            return -1;
        }
    }

    // writes products in the same format as the data file
    // Big O: O(n) depending on how many n lines are being written
    public boolean saveToFile(String fileName) {
        try {
            PrintWriter inventory_file = new PrintWriter(fileName, "UTF-8");

            for (Product product : products.values()) {
                inventory_file.println(product.getId() + "|" + product.getName() + "|" + product.getCategory() + "|"
                        + String.format("%.2f", product.getPrice()) + "|"
                        + product.getQuantity());
            }

            inventory_file.close();
            return true;

        } catch (IOException e) {
            System.out.println("Couldn't write file: " + e.getMessage());
            return false;
        }
    }
}
