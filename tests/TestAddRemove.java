/*
 * Name: Aahan Sharma
 * Student ID: 1050330
 * Date: December 3, 2026
 * Tests adding and removing products using fixed sample data, with no
 * keyboard input. Checks valid products, duplicates, invalid fields,
 * removal, and counts. Prints each result and stops on a failed check.
 */
public class TestAddRemove {
    private static int passed = 0;

    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        check("New inventory is empty", inventory.size() == 0);
        check("Remove from empty inventory",
                !inventory.removeProduct("P1"));
        check("Add first product",
                inventory.addProduct(product("P1", 4.99, 5)));
        check("Add second product",
                inventory.addProduct(product("P2", 2.50, 10)));
        check("Count products, not units", inventory.size() == 2);
        reject(inventory, product("P1", 100, 100), "Duplicate ID");
        check("Different inventory is independent",
                new Inventory().size() == 0);
        reject(inventory, null, "Null product");
        reject(inventory, product(null, 1, 1), "Null ID");
        reject(inventory, product("   ", 1, 1), "Blank ID");
        reject(inventory, product(" P3 ", 1, 1), "Padded ID");
        reject(inventory, product("P|3", 1, 1), "Delimiter in ID");
        reject(inventory, new Product("P3", null, "Food", 1, 1),
                "Null name");
        reject(inventory, new Product("P3", " ", "Food", 1, 1),
                "Blank name");
        reject(inventory, new Product("P3", "A|B", "Food", 1, 1),
                "Delimiter in name");
        reject(inventory, new Product("P3", "A\nB", "Food", 1, 1),
                "Line break in name");
        reject(inventory, new Product("P3", "Apple", null, 1, 1),
                "Null category");
        reject(inventory, new Product("P3", "Apple", " ", 1, 1),
                "Blank category");
        reject(inventory, new Product("P3", "Apple", "A|B", 1, 1),
                "Delimiter in category");
        reject(inventory, new Product("P3", "Apple", "A\rB", 1, 1),
                "Line break in category");
        reject(inventory, product("P3", -1, 1), "Negative price");
        reject(inventory, product("P3", Double.NaN, 1), "NaN price");
        reject(inventory, product("P3", Double.POSITIVE_INFINITY, 1),
                "Infinite price");
        reject(inventory, product("P3", 1, -1), "Negative quantity");
        check("Zero price and zero stock are allowed",
                inventory.addProduct(product("P3", 0, 0)));
        check("Zero-stock product is counted", inventory.size() == 3);
        check("IDs are case-sensitive",
                !inventory.removeProduct("p1"));
        check("Null removal is safe", !inventory.removeProduct(null));
        check("Missing ID is safe", !inventory.removeProduct("missing"));
        check("Failed removals keep count", inventory.size() == 3);
        check("Remove middle product", inventory.removeProduct("P2"));
        check("Count decreases", inventory.size() == 2);
        check("Repeated removal fails", !inventory.removeProduct("P2"));
        check("Reuse removed ID",
                inventory.addProduct(product("P2", 3, 2)));
        check("Remove first product", inventory.removeProduct("P1"));
        check("Remove zero-stock product", inventory.removeProduct("P3"));
        check("Remove final product", inventory.removeProduct("P2"));
        check("Inventory is empty again", inventory.size() == 0);
        System.out.println();
        System.out.println("All " + passed + " checks passed.");
    }

    private static Product product(String id, double price, int quantity) {
        return new Product(id, "Apple", "Food", price, quantity);
    }

    // rejected additions must leave the existing product count alone
    private static void reject(Inventory inventory, Product product,
            String label) {
        int before = inventory.size();
        boolean added = inventory.addProduct(product);
        check(label, !added && inventory.size() == before);
    }

    private static void check(String label, boolean correct) {
        if (!correct) {
            throw new AssertionError("FAIL: " + label);
        }
        passed++;
        System.out.println("PASS: " + label);
    }
}
