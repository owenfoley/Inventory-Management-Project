# Inventory Management Project

Simple console app in Java for keeping track of inventory.

## Files

- `src/Product.java` - one product (id, name, category, price, quantity)
- `src/Inventory.java` - all the inventory methods (add, remove, search, sell, restock, file i/o, admin)
- `src/Main.java` - driver / menu for testing everything
- `data/` - put the provided inventory data file here

## How to run

```
javac -d out src/*.java
java -cp out Main
```

Run it from the project folder so it can find `data/inventory.txt`.

## Status

`Inventory.java` is just a skeleton right now. Every method has a TODO
and a `Big-O: TODO` comment. Fill those in for whatever part you're doing.

- [ ] pick the data structure(s)
- [ ] add / remove
- [ ] search (id, name, category)
- [ ] sell / restock
- [ ] view in stock + size
- [ ] load / save (same format as the provided file)
- [ ] admin change category + real password
- [ ] Big-O comments for every method
- [ ] dry run of the driver for the report
