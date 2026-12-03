import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        Inventory inv = new Inventory();
        String dataFile = "data/inventory.txt"; // TODO: real file name

        System.out.println("1. Load " + dataFile);
        System.out.println("2. Start with empty inventory");
        int start = readInt("Choose: ");
        if (start == 1) {
            int count = inv.loadFromFile(dataFile);
            if (count == -1) {
                System.out.println("Could not load file. Starting empty.");
            } else {
                System.out.println("Loaded " + count + " products.");
            }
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
                    System.out.println("Could not add product. ID may already exist.");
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
            } else if (choice != 0) {
                System.out.println("Invalid option.");
            }
        }
        System.out.println("Goodbye!");
    }

    // only shows the first 10 so it doesn't print everything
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

    // keeps asking until the user types a whole number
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
