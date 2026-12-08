# Inventory Management Project

Simple console app in Java for keeping track of inventory.

## Files

- `src/Product.java` - one product (id, name, category, price, quantity)
- `src/Inventory.java` - all the inventory methods (add, remove, search, sell, restock, file i/o, admin)
- `src/Main.java` - driver / menu for testing everything
- `data/inventory.txt` - the provided data file (id|name|category|price|quantity)

## How to run

```
javac -d out src/*.java
java -cp out Main
```

It looks for `inventory.txt` in the same folder or in `data/`. If it can't find it, it asks you to type the path. After loading it runs through every method once, then opens the menu. Pick 12 in the menu to clear everything and test from an empty inventory.

## Status

`Inventory.java` is just a skeleton right now. Every method has a todo
and a `big o: ?` comment. Fill those in for whatever part you're doing.

Admin password: admin76

- [ ] pick the data structure(s)
- [ ] add / remove
- [ ] search (id, name, category)
- [ ] sell / restock
- [ ] view in stock + size
- [ ] load / save (same format as the provided file)
- [ ] admin change category
- [ ] Big-O comments for every method
- [ ] dry run of the driver for the report
