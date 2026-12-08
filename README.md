# Inventory Management Project

Simple console app in Java for keeping track of inventory.

## Files

- `src/Product.java` - one product (id, name, category, price, quantity)
- `src/Inventory.java` - all the inventory methods (add, remove, search, sell, restock, file i/o, admin) plus the driver/menu at the bottom
- `data/inventory.txt` - the provided data file (id|name|category|price|quantity)

## How to run

```
javac -d out src/*.java
java -cp out Inventory
```

It looks for `inventory.txt` in the same folder or in `data/`. If it can't find it, it asks you to type the path. After loading it runs through every method once, then opens the menu. Pick 12 in the menu to clear everything and test from an empty inventory.

## Status

All the methods are done and the driver is at the bottom of `Inventory.java`, so we only turn in `Product.java` and `Inventory.java`.

Admin password: admin76

- [x] data structure (LinkedHashMap by id)
- [x] add / remove
- [x] search (id, name, category)
- [x] sell / restock
- [x] view in stock + size
- [x] load / save (same format as the provided file)
- [x] admin change category
- [x] Big-O comments for every method
- [ ] dry run of the driver for the report
