// to run: javac *.java then java Main
// it looks for inventory.txt in the same folder (or a data folder).
// if it cant find it, it asks you to type where the file is.
// after loading it tests every method, then shows the menu. pick 12 to start empty.
// admin password is admin76

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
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
                System.out.println("Could not load file. Starting empty.");
            } else {
                System.out.println("Loaded " + count + " products.");
                runWalkthrough(inv);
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
                if (inv.addProduct(new Product(id, name, category, price, qty))) {
                    System.out.println("Product added.");
                } else {
                    System.out.println("Product was not added.");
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
                if (p == null) {
                    System.out.println("Product not found.");
                } else {
                    System.out.println(p);
                }
            } else if (choice == 4) {
                printList(inv.searchByName(readLine("Name: ")));
            } else if (choice == 5) {
                printList(inv.searchByCategory(readLine("Category: ")));
            } else if (choice == 6) {
                String id = readLine("ID: ");
                int amount = readInt("Amount to sell: ");
                if (inv.sellProduct(id, amount)) {
                    System.out.println("Sold " + amount + ".");
                } else {
                    System.out.println("Could not sell. Check ID, amount, and stock.");
                }
            } else if (choice == 7) {
                String id = readLine("ID: ");
                int amount = readInt("Amount to add: ");
                if (inv.restockProduct(id, amount)) {
                    System.out.println("Restocked " + amount + ".");
                } else {
                    System.out.println("Could not restock. Check ID and amount.");
                }
            } else if (choice == 8) {
                printList(inv.getInStockProducts());
                System.out.println("Total products: " + inv.size());
            } else if (choice == 9) {
                String file = readLine("File name: ");
                if (inv.saveToFile(file)) {
                    System.out.println("Saved.");
                } else {
                    System.out.println("Could not save file.");
                }
            } else if (choice == 10) {
                String file = readLine("File name: ");
                int count = inv.loadFromFile(file);
                if (count == -1) {
                    System.out.println("Could not load file.");
                } else {
                    System.out.println("Loaded " + count + " products.");
                }
            } else if (choice == 11) {
                String password = readLine("Admin password: ");
                String id = readLine("ID: ");
                String category = readLine("New category: ");
                if (inv.changeCategory(password, id, category)) {
                    System.out.println("Category changed.");
                } else {
                    System.out.println("Could not change category. Check password and ID.");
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
        System.out.println("===== Testing every method =====");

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

        heading("10. Save to inventory_saved.txt and load it back");
        if (inv.saveToFile("inventory_saved.txt")) {
            Inventory check = new Inventory();
            int loaded = check.loadFromFile("inventory_saved.txt");
            System.out.println("Saved " + inv.size() + " products and loaded " + loaded + " back.");
        }

        System.out.println();
        System.out.println("===== Done testing =====");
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
