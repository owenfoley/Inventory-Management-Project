/* Repeatable report driver, December 7, 2026. */
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class InventoryDryRun {
    public static void main(String[] args) throws Exception {
        Inventory inv = new Inventory();
        System.out.println("Load provided file: "
                + inv.loadFromFile("data/inventory.txt") + " products");
        ArrayList<Product> stock = inv.getInStockProducts();
        System.out.println("Stock sample (first 3):");
        for (int i = 0; i < 3 && i < stock.size(); i++) {
            System.out.println(stock.get(i));
        }
        System.out.println("Total records: " + inv.size()
                + "; in stock: " + stock.size());
        System.out.println("ID ELEC-001: " + inv.searchById("ELEC-001"));
        System.out.println("Name 'wireless mouse': "
                + inv.searchByName("wireless mouse").size() + " matches");
        System.out.println("Category 'electronics': "
                + inv.searchByCategory("electronics").size() + " matches");
        System.out.println("Missing ID: " + inv.searchById("MISSING"));
        inv = new Inventory();
        System.out.println("Start empty: " + inv.size());
        System.out.println("Add P1: " + inv.addProduct(
                new Product("P1", "Notebook", "Statonery", 2.5, 5)));
        System.out.println("Duplicate P1: " + inv.addProduct(
                new Product("P1", "Notebook", "Statonery", 2.5, 5)));
        System.out.println("Sell 2: " + inv.sellProduct("P1", 2));
        System.out.println("Sell 99: " + inv.sellProduct("P1", 99));
        System.out.println("Restock 4: " + inv.restockProduct("P1", 4));
        System.out.println("Wrong password: "
                + inv.changeCategory("wrong", "P1", "Stationery"));
        System.out.println("Correct category: "
                + inv.changeCategory("admin76", "P1", "Stationery"));
        System.out.println("Category 'stationery': "
                + inv.searchByCategory("stationery").size() + " match");
        System.out.println(inv.searchById("P1"));
        Path saved = Files.createTempFile("inventory-dry-run-", ".txt");
        try {
            System.out.println("Save: " + inv.saveToFile(saved.toString()));
            System.out.println("Saved record: " + Files.readAllLines(saved).get(0));
            System.out.println("Remove P1: " + inv.removeProduct("P1"));
            System.out.println("Count after removal: " + inv.size());
            System.out.println("Reload: " + inv.loadFromFile(saved.toString()));
            System.out.println("Restored: " + inv.searchById("P1"));
            System.out.println("Sell remaining 7: " + inv.sellProduct("P1", 7));
            System.out.println("Stock results: " + inv.getInStockProducts().size()
                    + "; total records: " + inv.size());
        } finally {
            Files.deleteIfExists(saved);
        }
        System.out.println("Dry run complete.");
    }
}
