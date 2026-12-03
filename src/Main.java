import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Inventory inventory = new Inventory();
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("=== Inventory Menu ===");
            System.out.println("1. Add product");
            System.out.println("2. View all products");
            System.out.println("3. Remove product");
            System.out.println("4. Update stock");
            System.out.println("5. Search by name");
            System.out.println("0. Quit");
            System.out.print("Choose an option: ");
            String choice = scan.nextLine();

            if (choice.equals("1")) {
                System.out.print("ID: ");
                String id = scan.nextLine();
                System.out.print("Name: ");
                String name = scan.nextLine();
                System.out.print("Quantity: ");
                int qty = Integer.parseInt(scan.nextLine());
                System.out.print("Price: ");
                double price = Double.parseDouble(scan.nextLine());

                if (inventory.addProduct(new Product(id, name, qty, price))) {
                    System.out.println("Added " + name);
                } else {
                    System.out.println("A product with that ID already exists.");
                }
            } else if (choice.equals("2")) {
                inventory.printAll();
            } else if (choice.equals("3")) {
                System.out.print("ID of product to remove: ");
                String id = scan.nextLine();
                if (inventory.removeProduct(id)) {
                    System.out.println("Removed.");
                } else {
                    System.out.println("Couldn't find that ID.");
                }
            } else if (choice.equals("4")) {
                System.out.print("ID: ");
                String id = scan.nextLine();
                Product p = inventory.findById(id);
                if (p == null) {
                    System.out.println("Couldn't find that ID.");
                } else {
                    // positive number adds stock, negative takes it away
                    System.out.print("Change in quantity (ex. 10 or -3): ");
                    int change = Integer.parseInt(scan.nextLine());
                    if (p.getQuantity() + change < 0) {
                        System.out.println("Not enough in stock for that.");
                    } else {
                        p.setQuantity(p.getQuantity() + change);
                        System.out.println(p.getName() + " now has " + p.getQuantity());
                    }
                }
            } else if (choice.equals("5")) {
                System.out.print("Search for: ");
                inventory.searchByName(scan.nextLine());
            } else if (choice.equals("0")) {
                running = false;
            } else {
                System.out.println("Not a valid option.");
            }
        }

        System.out.println("Bye!");
        scan.close();
    }
}
