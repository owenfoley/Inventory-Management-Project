import java.util.ArrayList;

// holds all the products and does the actual work on them
public class Inventory {
    private ArrayList<Product> products;

    public Inventory() {
        products = new ArrayList<Product>();
    }

    // returns false if the id is already taken
    public boolean addProduct(Product p) {
        if (findById(p.getId()) != null) {
            return false;
        }
        products.add(p);
        return true;
    }

    public Product findById(String id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equalsIgnoreCase(id)) {
                return products.get(i);
            }
        }
        return null;
    }

    // returns false if nothing matched
    public boolean removeProduct(String id) {
        Product p = findById(id);
        if (p == null) {
            return false;
        }
        products.remove(p);
        return true;
    }

    // prints anything whose name has the search text in it (not case sensitive)
    public void searchByName(String text) {
        boolean found = false;
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            if (p.getName().toLowerCase().contains(text.toLowerCase())) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matches.");
        }
    }

    public void printAll() {
        if (products.size() == 0) {
            System.out.println("Inventory is empty.");
            return;
        }
        for (int i = 0; i < products.size(); i++) {
            System.out.println(products.get(i));
        }
    }
}
