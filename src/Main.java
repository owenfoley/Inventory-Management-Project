import java.util.ArrayList;
import java.util.Scanner;

// driver for testing everything from the user's side.
// all the real logic is in Inventory, this just reads input and prints results
public class Main {
    static Scanner scan = new Scanner(System.in);
    static Inventory inventory = new Inventory();

    // how many products to show at once so we don't dump all 200
    static final int PREVIEW_SIZE = 10;

    // TODO: swap in the real name once the provided data file is added
    static final String DATA_FILE = "data/inventory.txt";

    public static void main(String[] args) {
        startup();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scan.nextLine().trim();

            if (choice.equals("1")) {
                addProduct();
            } else if (choice.equals("2")) {
                removeProduct();
            } else if (choice.equals("3")) {
                searchProducts();
            } else if (choice.equals("4")) {
                sellProduct();
            } else if (choice.equals("5")) {
                restockProduct();
            } else if (choice.equals("6")) {
                viewInStock();
            } else if (choice.equals("7")) {
                saveFile();
            } else if (choice.equals("8")) {
                loadFile();
            } else if (choice.equals("9")) {
                changeCategory();
            } else if (choice.equals("0")) {
                running = false;
            } else {
                System.out.println("Not a valid option, try again.");
            }
        }
        System.out.println("Bye!");
    }

    // spec says we load the data file first, but also has to be testable
    // from an empty inventory, so let the user pick
    static void startup() {
        System.out.println("Welcome to the Inventory Management System");
        System.out.println("1. Load " + DATA_FILE);
        System.out.println("2. Start with an empty inventory");
        String choice = readLine("Choose: ");

        if (choice.equals("2")) {
            System.out.println("Starting empty.");
            return;
        }
        int count = inventory.loadFromFile(DATA_FILE);
        if (count < 0) {
            System.out.println("Couldn't load " + DATA_FILE + ", starting empty.");
        } else {
            System.out.println("Loaded " + count + " products.");
        }
    }

    static void printMenu() {
        System.out.println();
        System.out.println("===== Inventory Menu =====");
        System.out.println("1. Add product");
        System.out.println("2. Remove product");
        System.out.println("3. Search products");
        System.out.println("4. Sell product");
        System.out.println("5. Restock product");
        System.out.println("6. View products in stock");
        System.out.println("7. Save to file");
        System.out.println("8. Load from file");
        System.out.println("9. Change category (admin)");
        System.out.println("0. Quit");
        System.out.print("Choose an option: ");
    }

    // ---------- menu actions ----------

    static void addProduct() {
        String id = readLine("Product ID: ");
        String name = readLine("Name: ");
        String category = readLine("Category: ");
        double price = readDouble("Price: ");
        int qty = readInt("Quantity: ");

        if (inventory.addProduct(new Product(id, name, category, price, qty))) {
            System.out.println("Added " + name + ".");
        } else {
            System.out.println("Couldn't add it (ID might already exist).");
        }
    }

    static void removeProduct() {
        String id = readLine("ID of product to remove: ");
        if (inventory.removeProduct(id)) {
            System.out.println("Removed " + id + ".");
        } else {
            System.out.println("No product with ID " + id + ".");
        }
    }

    static void searchProducts() {
        System.out.println("Search by: 1. ID  2. Name  3. Category");
        String type = readLine("Choose: ");

        if (type.equals("1")) {
            Product p = inventory.searchById(readLine("ID: "));
            if (p == null) {
                System.out.println("No product with that ID.");
            } else {
                System.out.println(p);
            }
        } else if (type.equals("2")) {
            printPreview(inventory.searchByName(readLine("Name: ")));
        } else if (type.equals("3")) {
            printPreview(inventory.searchByCategory(readLine("Category: ")));
        } else {
            System.out.println("Not a valid search option.");
        }
    }

    static void sellProduct() {
        String id = readLine("ID: ");
        int amount = readInt("How many to sell: ");
        if (inventory.sellProduct(id, amount)) {
            System.out.println("Sold " + amount + ".");
        } else {
            System.out.println("Sale didn't go through (bad ID, bad amount, or not enough stock).");
        }
    }

    static void restockProduct() {
        String id = readLine("ID: ");
        int amount = readInt("How many to add: ");
        if (inventory.restockProduct(id, amount)) {
            System.out.println("Restocked " + amount + ".");
        } else {
            System.out.println("Restock didn't go through (bad ID or bad amount).");
        }
    }

    static void viewInStock() {
        printPreview(inventory.getInStockProducts());
        System.out.println("Total products in inventory: " + inventory.size());
    }

    static void saveFile() {
        String file = readLine("File to save to: ");
        if (inventory.saveToFile(file)) {
            System.out.println("Saved to " + file + ".");
        } else {
            System.out.println("Couldn't save to " + file + ".");
        }
    }

    static void loadFile() {
        String file = readLine("File to load: ");
        int count = inventory.loadFromFile(file);
        if (count < 0) {
            System.out.println("Couldn't read " + file + ".");
        } else {
            System.out.println("Loaded " + count + " products.");
        }
    }

    static void changeCategory() {
        String password = readLine("Admin password: ");
        if (!inventory.checkAdminPassword(password)) {
            System.out.println("Wrong password.");
            return;
        }
        String id = readLine("Product ID: ");
        String category = readLine("New category: ");
        if (inventory.changeCategory(password, id, category)) {
            System.out.println("Category updated.");
        } else {
            System.out.println("Couldn't update category (check the ID).");
        }
    }

    // ---------- helpers ----------

    // only prints the first few so the screen doesn't get flooded
    static void printPreview(ArrayList<Product> list) {
        if (list.size() == 0) {
            System.out.println("Nothing found.");
            return;
        }
        int shown = Math.min(PREVIEW_SIZE, list.size());
        for (int i = 0; i < shown; i++) {
            System.out.println("  " + list.get(i));
        }
        if (list.size() > shown) {
            System.out.println("  ... and " + (list.size() - shown) + " more");
        }
        System.out.println(list.size() + " result(s).");
    }

    static String readLine(String prompt) {
        System.out.print(prompt);
        return scan.nextLine().trim();
    }

    // keeps asking until it gets a real whole number
    static int readInt(String prompt) {
        while (true) {
            String input = readLine(prompt);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            String input = readLine(prompt);
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
