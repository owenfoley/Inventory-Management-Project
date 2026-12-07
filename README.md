# Inventory Management Project

Java console inventory system. Run commands from this project folder.

## Build and run

```text
javac -encoding UTF-8 -d out src/*.java tests/*.java
java -cp out Main
```

Choose 1 to load the provided 200-product file or 2 to start empty. The menu
supports adding, removing, searching, selling, restocking, viewing stock,
saving, loading, and changing a category. Lists show at most ten results.
Admin test password: `admin76`.

## Matching and validation

- IDs are unique and case-sensitive. ID searches require the exact ID.
- Name searches match part of a name, ignoring case and query-edge spaces.
- Category searches match the whole category, ignoring case and edge spaces.
- Null or blank name/category queries return an empty list.
- Prices must be finite and nonnegative; quantities are nonnegative integers.
- Sales and restocks require positive amounts. Overselling and integer overflow
  are rejected without changing stock. Sold-out products remain stored.
- Text cannot contain pipes or line breaks. IDs cannot have surrounding spaces.
- Product setters remain simple; use Inventory operations for validated changes.

## Data files

UTF-8 text, no header, one product per line:

```text
id|name|category|price|quantity
```

Prices are plain numbers, without dollar signs or grouping separators.
Saving retains the numeric double value rather than rounding to two decimals.
Display text is separate from the file format. Zero-stock products are saved.

Loading **replaces** the current inventory only after all rows are valid.
A missing/unreadable file, malformed row, duplicate ID, or invalid product
returns -1 and preserves the current inventory. Blank rows are invalid; an
empty file is a valid empty inventory. A UTF-8 BOM on the first line is accepted.
Category spelling is preserved so an admin can correct it.

Saving validates the products and writes a temporary file in the destination
folder before replacing the destination. The parent folder must already exist.
It returns false on validation or file errors. This avoids truncating the old
file during writing, but cannot guarantee recovery from a system crash during
final replacement.

## Tests and report driver

```text
java -cp out TestAddRemove
java -cp out TestIntegration
java -cp out InventoryDryRun
```

Verified December 7, 2026 with OpenJDK 27: 38 add/remove checks and 272
integration checks passed. Integration checks cover every supplied record,
UTF-8 save/reload, invalid files, search matching, stock boundaries, admin
validation, and preserving existing data when operations fail.

InventoryDryRun begins by loading the supplied file, shows three products and
the total, exercises every public Inventory method, then demonstrates the
empty-inventory workflow. Its full output is in docs/driver-output.txt.
Main is the interactive driver for manual testing, including empty startup.

## Files to submit

src/Product.java, src/Inventory.java, the project document, and the separate
team document. The repository also includes the interactive driver, automated
tests, and the provided data file. Big-O comments are in Inventory.java.
