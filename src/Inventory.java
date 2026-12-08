// to run: javac *.java then java Inventory
// it looks for inventory.txt in the same folder (or a data folder).
// if it cant find it, it asks you to type where the file is.
// after loading it tests every method, then shows the menu. pick 12 to start empty.
// admin password is admin76

//imports on top for file management
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/*
 * Add/remove contribution: Aahan Sharma, student ID 1050330
 * Date: December 3, 2026
 * Stores products by unique, case sensitive IDs. when adding a product
 * it checks its details and rejects duplicate IDs. Removing uses the ID,
 * and size reports how many different products are stored, including
 * products with no stock. Wrong additions print a specific reason
 * and return false without changing the inventory.
 */

public class Inventory {

    // ids give us a quick lookup, and insertion order keeps the output predictable
    // teammates can use products.get(id) and products.values()
    private final LinkedHashMap<String, Product> products;

    private String adminPassword = "admin76";

    // starts with an empty map
    // big o: O(1)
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

    // This keeps text compatible with the one product per line file format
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
        Product found = products.get(id);
        if (found == null) {
            System.out.println("No match based on search identifier");
            return null;
        }
        return found;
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
    //Checking the new category takes O(c), and c represents the character count.    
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
                if (skipped == 1) {
                    System.out.println("Skipped 1 product that was already in the inventory.");
                } else {
                    System.out.println("Skipped " + skipped + " products that were already in the inventory.");
                }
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

            // PrintWriter doesnt throw errors while writing, so ask it if anything went wrong
            if (inventory_file.checkError()) {
                System.out.println("Something went wrong while writing " + fileName + ".");
                inventory_file.close();
                return false;
            }

            inventory_file.close();
            return true;

        } catch (IOException e) {
            System.out.println("Couldn't write file: " + e.getMessage());
            return false;
        }
    }




    
    // ---- driver (menu + testing) ----
    // this used to be in Main.java but we can only turn in Product.java and Inventory.java

    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        Inventory inv = new Inventory();

        // look for the file in the same folder first, then the data folder
        String dataFile = "inventory.txt";
        if (!new File(dataFile).exists()) {
            dataFile = "data/inventory.txt";
        }

        // if its not there ask the user where it is
        while (!new File(dataFile).exists()) {
            System.out.println("Couldn't find inventory.txt.");
            dataFile = readLine("Type the path to inventory.txt (or press Enter to start empty): ");
            if (dataFile.equals("")) {
                break;
            }
        }

        // load it right away like the instructions say
        if (!dataFile.equals("")) {
            System.out.println("Loading " + dataFile + "...");
            int count = inv.loadFromFile(dataFile);
            if (count == -1) {
                System.out.println("Starting with an empty inventory.");
            } else {
                System.out.println("Loaded " + count + " products.");
                // test on a separate copy so the menu still starts with the original data
                Inventory testCopy = new Inventory();
                testCopy.loadFromFile(dataFile);
                runWalkthrough(testCopy);
                readLine("Press Enter to go to the menu...");
            }
        } else {
            System.out.println("Starting with an empty inventory.");
        }

        int choice = -1;
        while (choice != 0) {
            System.out.println();
            System.out.println("1. Add product");
            System.out.println("2. Remove product");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by name");
            System.out.println("5. Search by category");
            System.out.println("6. Sell product");
            System.out.println("7. Restock product");
            System.out.println("8. View products in stock");
            System.out.println("9. Save to file");
            System.out.println("10. Load from file");
            System.out.println("11. Change category (admin)");
            System.out.println("12. Clear inventory (start empty)");
            System.out.println("0. Quit");
            choice = readInt("Choose: ");

            if (choice == 1) {
                String id = readLine("ID: ");
                String name = readLine("Name: ");
                String category = readLine("Category: ");
                double price = readDouble("Price: ");
                int qty = readInt("Quantity: ");
                // addProduct already says what's wrong if it fails
                if (inv.addProduct(new Product(id, name, category, price, qty))) {
                    System.out.println("Product added.");
                }
            } else if (choice == 2) {
                String id = readLine("ID: ");
                if (inv.removeProduct(id)) {
                    System.out.println("Product removed.");
                } else {
                    System.out.println("Product not found.");
                }
            } else if (choice == 3) {
                Product p = inv.searchById(readLine("ID: "));
                if (p != null) {
                    System.out.println(p);
                }
            } else if (choice == 4) {
                ArrayList<Product> found = inv.searchByName(readLine("Name: "));
                if (found.size() > 0) {
                    printList(found);
                }
            } else if (choice == 5) {
                ArrayList<Product> found = inv.searchByCategory(readLine("Category: "));
                if (found.size() > 0) {
                    printList(found);
                }
            } else if (choice == 6) {
                String id = readLine("ID: ");
                int amount = readInt("Amount to sell: ");
                if (inv.sellProduct(id, amount)) {
                    System.out.println("Sold " + amount + ".");
                }
            } else if (choice == 7) {
                String id = readLine("ID: ");
                int amount = readInt("Amount to add: ");
                if (inv.restockProduct(id, amount)) {
                    System.out.println("Restocked " + amount + ".");
                }
            } else if (choice == 8) {
                printList(inv.getInStockProducts());
                System.out.println("Total products: " + inv.size());
            } else if (choice == 9) {
                String file = readLine("File name: ");
                if (inv.saveToFile(file)) {
                    System.out.println("Saved.");
                }
            } else if (choice == 10) {
                String file = readLine("File name: ");
                int count = inv.loadFromFile(file);
                if (count != -1) {
                    System.out.println("Loaded " + count + " products.");
                }
            } else if (choice == 11) {
                String password = readLine("Admin password: ");
                String id = readLine("ID: ");
                String category = readLine("New category: ");
                if (inv.changeCategory(password, id, category)) {
                    System.out.println("Category changed.");
                }
            } else if (choice == 12) {
                // new empty inventory so you can test everything from scratch
                inv = new Inventory();
                System.out.println("Inventory cleared. Total products: " + inv.size());
            } else if (choice != 0) {
                System.out.println("Invalid option.");
            }
        }
        System.out.println("Goodbye!");
    }

    // goes through every Inventory method once with the real data
    // so you can see everything working before using the menu
    public static void runWalkthrough(Inventory inv) {
        System.out.println();
        System.out.println("===== Testing Every Method =====");

        heading("1. Products in stock");
        printList(inv.getInStockProducts());
        System.out.println("Total products: " + inv.size());

        heading("2. Search by ID: ELEC-001");
        System.out.println(inv.searchById("ELEC-001"));
        heading("Search by an ID that doesn't exist: ABC-999");
        inv.searchById("ABC-999");

        heading("3. Search by name: Wireless Mouse");
        printList(inv.searchByName("Wireless Mouse"));

        heading("4. Search by category: Audio");
        printList(inv.searchByCategory("Audio"));

        heading("5. Sell 3 of ELEC-001");
        if (inv.sellProduct("ELEC-001", 3)) {
            System.out.println("Sold 3. Now: " + inv.searchById("ELEC-001"));
        }
        heading("Try to sell 1000 of ELEC-001");
        inv.sellProduct("ELEC-001", 1000);

        heading("6. Restock 10 of ELEC-001");
        if (inv.restockProduct("ELEC-001", 10)) {
            System.out.println("Restocked 10. Now: " + inv.searchById("ELEC-001"));
        }
        heading("Try to restock -5 of ELEC-001");
        inv.restockProduct("ELEC-001", -5);

        heading("7. Fix the typo Kitcen -> Kitchen with the wrong password");
        inv.changeCategory("wrongpass", "HOME-117", "Kitchen");
        heading("Same thing with the admin password");
        if (inv.changeCategory("admin76", "HOME-117", "Kitchen")) {
            System.out.println("Changed. Now: " + inv.searchById("HOME-117"));
        }

        heading("8. Add a new product TEST-001");
        if (inv.addProduct(new Product("TEST-001", "Desk Fan", "Home & Office", 19.99, 4))) {
            System.out.println("Added. Total products: " + inv.size());
        }
        heading("Try to add TEST-001 again");
        inv.addProduct(new Product("TEST-001", "Desk Fan", "Home & Office", 19.99, 4));

        heading("9. Remove TEST-001");
        if (inv.removeProduct("TEST-001")) {
            System.out.println("Removed. Total products: " + inv.size());
        }

        // pick a file name that isnt taken so we never overwrite someone's file
        String testFile = "walkthrough_test.txt";
        int n = 2;
        while (new File(testFile).exists()) {
            testFile = "walkthrough_test" + n + ".txt";
            n++;
        }

        heading("10. Save to " + testFile + " and load it back");
        if (inv.saveToFile(testFile)) {
            Inventory check = new Inventory();
            int loaded = check.loadFromFile(testFile);
            System.out.println("Saved " + inv.size() + " products and loaded " + loaded + " back.");
            // dont leave the test file lying around
            new File(testFile).delete();
        }

        System.out.println();
        System.out.println("===== Done Testing =====");
        System.out.println("(that was on a copy, the menu still has the original data)");
    }

    
    public static void heading(String text) {
        System.out.println();
        System.out.println("-- " + text);
    }

    
    // only show first 10 so it doesnt print all 200
    public static void printList(ArrayList<Product> list) {
        if (list.size() == 0) {
            System.out.println("No products found.");
            return;
        }
        for (int i = 0; i < list.size() && i < 10; i++) {
            System.out.println(list.get(i));
        }
        if (list.size() > 10) {
            System.out.println("... and " + (list.size() - 10) + " more");
        }
    }

    

    public static String readLine(String prompt) {
        System.out.print(prompt);
        // if there's no more input (like ctrl+d) just quit instead of crashing
        if (!scan.hasNextLine()) {
            System.out.println();
            System.out.println("No more input, quitting.");
            System.exit(0);
        }
        return scan.nextLine().trim();
    }


    
    // keep asking till they type a whole number
    public static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }


    
    public static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
