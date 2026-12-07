/*
 * Integration checks, December 7, 2026.
 * Runs without a test framework. Stops immediately on a failed check.
 */
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;

public class TestIntegration {
    private static int passed;

    public static void main(String[] args) throws Exception {
        Inventory inv = new Inventory();
        check("provided file loads", inv.loadFromFile("data/inventory.txt")
                == 200 && inv.size() == 200);
        check("known product", inv.searchById("ELEC-001").getQuantity() == 33);
        check("exact ID", inv.searchById("elec-001") == null);
        check("null ID", inv.searchById(null) == null);
        check("missing ID", inv.searchById("missing") == null);
        check("partial name", inv.searchByName(" WIRELESS MOU ")
                .contains(inv.searchById("ELEC-001")));
        check("blank name", inv.searchByName(" ").isEmpty());
        check("null name", inv.searchByName(null).isEmpty());
        check("missing name", inv.searchByName("zzzzzzz").isEmpty());
        check("category case", !inv.searchByCategory(" electronics ").isEmpty());
        check("category not partial", inv.searchByCategory("electro").isEmpty());
        check("blank category", inv.searchByCategory(" ").isEmpty());
        check("null category", inv.searchByCategory(null).isEmpty());
        Locale oldLocale = Locale.getDefault();
        Locale.setDefault(Locale.forLanguageTag("tr-TR"));
        check("locale independent search",
                inv.searchByName("WIRELESS MOUSE")
                .contains(inv.searchById("ELEC-001")));
        Locale.setDefault(oldLocale);

        Inventory small = new Inventory();
        small.addProduct(new Product("A", "Café 茶", "Food", 1.2345, 5));
        small.addProduct(new Product("B", "Notebook", "Stationery", 0, 0));
        check("sell", small.sellProduct("A", 2)
                && small.searchById("A").getQuantity() == 3);
        check("oversell", !small.sellProduct("A", 4));
        check("zero sale", !small.sellProduct("A", 0));
        check("negative sale", !small.sellProduct("A", -1));
        check("missing sale", !small.sellProduct("missing", 1));
        check("null sale", !small.sellProduct(null, 1));
        check("sell out", small.sellProduct("A", 3)
                && small.size() == 2 && small.getInStockProducts().isEmpty());
        check("restock", small.restockProduct("A", 7));
        check("zero restock", !small.restockProduct("A", 0));
        check("negative restock", !small.restockProduct("A", -1));
        check("missing restock", !small.restockProduct("missing", 1));
        check("null restock", !small.restockProduct(null, 1));
        check("restock maximum", small.restockProduct("B", Integer.MAX_VALUE));
        check("overflow rejected", !small.restockProduct("B", 1)
                && small.searchById("B").getQuantity() == Integer.MAX_VALUE);
        check("stock order", small.getInStockProducts().get(0).getId().equals("A"));
        ArrayList<Product> result = small.getInStockProducts();
        result.clear();
        check("independent list", small.size() == 2);
        check("wrong password", !small.changeCategory("wrong", "A", "Drinks"));
        check("null password", !small.changeCategory(null, "A", "Drinks"));
        check("missing admin ID", !small.changeCategory("admin76", "X", "Drinks"));
        check("null admin ID", !small.changeCategory("admin76", null, "Drinks"));
        check("invalid category", !small.changeCategory("admin76", "A", "a|b"));
        check("blank category change", !small.changeCategory("admin76", "A", " "));
        check("admin change", small.changeCategory("admin76", "A", "Drinks"));
        check("search after change", small.searchByCategory("Food").isEmpty()
                && small.searchByCategory("drinks").size() == 1);

        Path dir = Files.createTempDirectory("inventory-tests-");
        try {
            Path saved = dir.resolve("saved.txt");
            check("save", small.saveToFile(saved.toString()));
            String text = new String(Files.readAllBytes(saved), StandardCharsets.UTF_8);
            check("exact format", text.startsWith("A|Café 茶|Drinks|1.2345|7"));
            Inventory restored = new Inventory();
            restored.addProduct(new Product("OLD", "old", "old", 1, 1));
            check("replace on load", restored.loadFromFile(saved.toString()) == 2
                    && restored.searchById("OLD") == null);
            check("UTF-8 round trip", restored.searchById("A").getName().equals("Café 茶"));
            check("price round trip", restored.searchById("A").getPrice() == 1.2345);
            check("quantity round trip", restored.searchById("B").getQuantity()
                    == Integer.MAX_VALUE);
            check("order round trip", restored.getInStockProducts().get(0).getId().equals("A"));
            check("null load", restored.loadFromFile(null) == -1);
            check("blank load", restored.loadFromFile(" ") == -1);
            check("missing load", restored.loadFromFile(dir.resolve("absent").toString()) == -1);
            check("invalid path load", restored.loadFromFile("bad\u0000path") == -1);
            String[] bad = {"missing|fields", "X|name|cat|oops|2",
                    "X|name|cat|1|1.5", "X|name|cat|NaN|2",
                    "X|name|cat|1|-1", "X|name|cat|1|2147483648",
                    "X|name|cat|1|2|extra", "X||cat|1|2", "",
                    "X|name|cat|1|2\nX|duplicate|cat|1|2"};
            Path invalid = dir.resolve("invalid.txt");
            for (String record : bad) {
                Files.write(invalid, ("Y|valid|cat|1|1\n" + record + "\n")
                        .getBytes(StandardCharsets.UTF_8));
                check("bad file preserves inventory", restored.loadFromFile(invalid.toString()) == -1
                        && restored.size() == 2 && restored.searchById("Y") == null);
            }
            Files.write(invalid, new byte[] {(byte) 0xC3, (byte) 0x28});
            check("invalid UTF-8", restored.loadFromFile(invalid.toString()) == -1);
            check("null save", !small.saveToFile(null));
            check("blank save", !small.saveToFile(" "));
            check("invalid path save", !small.saveToFile("bad\u0000path"));
            check("missing parent save", !small.saveToFile(dir.resolve("missing/file").toString()));
            check("directory save", !small.saveToFile(dir.toString()));
            small.searchById("A").setName("bad|name");
            check("invalid setter value not saved", !small.saveToFile(saved.toString()));
            check("old file preserved", text.equals(new String(Files.readAllBytes(saved),
                    StandardCharsets.UTF_8)));
            Path empty = dir.resolve("empty.txt");
            check("save empty", new Inventory().saveToFile(empty.toString()));
            check("load empty clears", restored.loadFromFile(empty.toString()) == 0
                    && restored.size() == 0);
            Files.write(empty, "\uFEFFZ|Name|Cat|2.5|0\r\n".getBytes(StandardCharsets.UTF_8));
            check("BOM and CRLF", restored.loadFromFile(empty.toString()) == 1
                    && restored.searchById("Z") != null);
            check("full dataset save", inv.saveToFile(saved.toString()));
            check("full dataset reload", restored.loadFromFile(saved.toString()) == 200);
            for (String line : Files.readAllLines(Path.of("data/inventory.txt"))) {
                String[] fields = line.split("\\|");
                Product p = restored.searchById(fields[0]);
                check("dataset record " + fields[0], p != null
                        && p.getName().equals(fields[1])
                        && p.getCategory().equals(fields[2])
                        && p.getPrice() == Double.parseDouble(fields[3])
                        && p.getQuantity() == Integer.parseInt(fields[4]));
            }
        } finally {
            try (java.util.stream.Stream<Path> files = Files.list(dir)) {
                for (Path path : (Iterable<Path>) files::iterator) {
                    Files.deleteIfExists(path);
                }
            }
            Files.deleteIfExists(dir);
        }
        System.out.println("All " + passed + " integration checks passed.");
    }

    private static void check(String label, boolean condition) {
        if (!condition) {
            throw new AssertionError(label);
        }
        passed++;
    }
}
