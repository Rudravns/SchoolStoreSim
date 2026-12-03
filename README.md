# School Store Simulator

A Java console project for simulating a small school store. This is a **work in progress** and is being developed as a partner project with [xgamerz2020-rgb](https://github.com/xgamerz2020-rgb).

## Project basis

The project is based on the AP Computer Science A School Store project, which brings together the older AP CSA Units 1-6 through one-dimensional arrays. Its learning goal is to design classes and objects, then use decisions, loops, and arrays to manage changing data and explain the results.

The assignment's intended program uses a `Product` class for individual products and a runner class to manage the store. A `Product[]` holds inventory, and a `double[]` records successful sale totals. The project is meant to demonstrate object-oriented design, input validation, array traversal and algorithms, and sales reporting. The teacher guide clarifies that this is the older Units 1-6 scope; it does not require `ArrayList`, two-dimensional arrays, inheritance, or recursion.

## Current status

The project is not finished and does not yet meet the complete assignment checklist.

What is currently implemented:

- A console welcome screen and a repeating inventory display.
- The six assignment product names and prices.
- Store prices and the customer's wallet loaded from `resources/inventory.json`.
- Single-item purchases by entering a product name (case-insensitive).
- The updated wallet saved back to `resources/inventory.json` without replacing the store inventory.
- A goodbye message when the user enters `exit` or standard input ends.
- Animated console text and divider formatting.

What remains for the assignment:

- The required `Product` class and its fields, constructors, accessors, and methods.
- Inventory stock quantities and per-product `totalSold` tracking.
- The required `Product[]` inventory and 20-entry `double[]` sale history.
- The nine-option menu, including restocking, searching, price changes, simulation, and featured-product rotation.
- Sales reports, duplicate-name validation, reversed sale history, and the required test log and skills map.

The current implementation uses `Store` and `Inventory` classes with maps; it is not yet the required array-based `Product`/runner design. The existing purchase flow does not reduce product stock or record sales.

## Application data

The app reads `resources/inventory.json` from the repository root at startup. The file contains a `user` object with a numeric `wallet` and a `StoreInventory` object mapping product names to prices. The app saves the updated wallet to `user.wallet` after a purchase attempt while preserving the other JSON data.

The JSON is parsed and written with [JDecode](https://github.com/Rudravns/JDecode), resolved from JitPack by Gradle. Keep the `user.wallet` and `StoreInventory` fields in the file; missing or invalid values are reported as errors.

## Run the program

You need a JDK 21 installation. The Gradle wrapper is included.

From PowerShell:

```powershell
.\gradlew.bat run
```

The wallet persistence test can be run with:

```powershell
.\gradlew.bat :app:test --tests "*InventoryTest*"
```

Or use the included script:

```powershell
.\build.ps1
```

The script defaults to running the app. Other supported tasks include:

```powershell
.\build.ps1 -Task build
.\build.ps1 -Task test
```

The app prompts for a product name; enter `exit` to leave. To compile and package without starting the interactive app, run `.\gradlew.bat build`.

## Assignment starting inventory

The target assignment inventory is:

| Product | Price | Starting stock |
| --- | ---: | ---: |
| Water | $1.50 | 12 |
| Granola Bar | $2.00 | 8 |
| Notebook | $3.50 | 6 |
| Pen | $1.00 | 10 |
| Hoodie | $25.00 | 3 |
| Sticker | $0.75 | 10 |

These are the assignment's starting values. Stock tracking is not implemented yet in the current code.

## Planned menu

The completed assignment calls for a menu that repeats until Exit is selected:

1. Display inventory
2. Purchase a product
3. Restock a product
4. Search by name
5. Change a price
6. Display sales report
7. Simulate one customer
8. Rotate featured product
9. Exit

Invalid numeric menu choices should show an error and return to the menu. A purchase selects a product by number and a positive whole-number quantity. Only successful purchases are added to the sales history, and the history is limited to 20 sales. A simulated customer selects a valid product and a quantity from 1 through 3, then follows the same purchase rules.

## Required design and behavior

### `Product`

Each product should keep its data private:

- `name`: product name
- `price`: current price per unit
- `stock`: units available
- `totalSold`: units successfully sold, initially zero
- `productsCreated`: static count of constructed `Product` objects

The assignment requires constructors `Product(String name, double price, int stock)` and `Product(String name, double price)`. The second constructor uses stock 10 and is intended for Pen. Each construction increments the static counter exactly once.

Required behavior includes getters, `getProductsCreated()`, `sell(int quantity)`, `restock(int quantity)`, `setPrice(double newPrice)`, and a readable `toString()`. A sale succeeds only when the quantity is positive and no greater than stock; a rejected sale changes nothing. Restocking and price changes accept only positive values.

### Arrays and purchase history

- `Product[] inventory` has six initialized, distinct products.
- `double[] saleTotals` has capacity 20; `saleCount` starts at zero.
- Only indices `0` through `saleCount - 1` contain completed sales. Unused zero-filled entries are not sales.
- On a successful purchase, record `quantity * current price`, then increment `saleCount`.
- A full history rejects another purchase before changing product stock.
- A price change does not change totals for earlier sales.
- Rotating the featured product moves the first reference to the end of the same inventory array and shifts the other references left; it does not construct replacement products.

The runner should include `displayInventory(Product[])`, `findProduct(Product[], String)`, `hasDuplicateNames(Product[])`, `totalRevenue(double[], int)`, and `reverseSales(double[], int)`. Duplicate detection compares each pair once. The reversed history is a new array containing only completed sales, newest first; the original history stays unchanged.

### Search, labels, and reports

- Name search uses case-sensitive `indexOf` and displays every partial match. An empty query is rejected.
- `findProduct` uses exact `String.equals` matching and is used by a working feature.
- Short product labels use the first three characters, or the whole name when shorter, with safe `length()` and `substring()` bounds.
- The sales report calculates revenue, successful sale count, average sale value, and average units per sale from the arrays. With no sales, averages are unavailable.
- It also reports the highest and lowest current prices and product names (first in inventory order for ties), products with stock at most 2, whether any product is sold out, whether every product has sold at least one unit, the alphabetically first name, and the distance from a $100 revenue goal.
- Goal distance is `Math.abs(revenue - 100)`, alongside whether revenue is below, equal to, or above $100.

## AP CSA skills demonstrated by the target

| Area | Project evidence |
| --- | --- |
| Primitive types and expressions | Integer counts, double prices, Boolean results, arithmetic, casting, and increment/compound assignment |
| Objects and classes | Constructors, private fields, instance methods, `this`, overloaded constructors, a static counter, and `toString()` |
| Strings and Math | `equals`, `compareTo`, `indexOf`, `length`, `substring`, `Math.random`, and `Math.abs` |
| Selection | `if` / `else if` / `else`, meaningful `&&` and `||` conditions, and checking false results with `!` |
| Iteration | A `while` menu, indexed and enhanced `for` loops, and nested loops for duplicate detection |
| Arrays and methods | Object and primitive arrays, bounds checks, traversals, methods that accept arrays, and a method returning a new array |

The intended organization keeps `main` focused on coordinating work and puts operations in static helper methods. The teacher guide notes that Scanner is an input implementation choice, not a claim about AP exam requirements.

## Assignment test checklist

These are expected checks for the completed assignment, **not claims that the current implementation has passed them**:

| Test | Expected result |
| --- | --- |
| Startup | Six initialized products; `productsCreated` is 6. |
| No sales | Revenue and sale count are 0; averages unavailable; history empty. |
| Buy 2 Notebooks | Notebook stock 4, `totalSold` 2, one completed sale, revenue $7.00. |
| Buy all 3 Hoodies | Hoodie stock 0 and revenue $75.00; another Hoodie purchase is rejected. |
| Invalid requests | Product numbers 0 and 7, quantities 0 and -1, and buying 13 Waters do not change state. |
| Restock and price | Restock Pen by 5 to stock 15; reject restock -2 and price 0; accept price 1.25. |
| Price history | Buy 2 Waters at $1.50, change price to $2.00, then buy 1: revenue $5.00, average sale $2.50, and Water stock 9. |
| Search | `Note` finds Notebook; a missing term has no matches; an empty query is rejected. |
| Rotation and reversal | After one rotation, Granola Bar is first and Water last; product data and object count are unchanged; reversed history is a separate array. |
| Full history | After 20 successful sales, the next sale is rejected before stock changes; `saleCount` stays 20. |
| Other branches | Check invalid menu input, duplicate-name setup, short labels, and a simulated customer attempt. |

Additional reference checks from the teacher guide:

- A fresh report has highest price Hoodie ($25.00), lowest price Sticker ($0.75), alphabetically first Granola Bar, and is $100 below the revenue goal.
- Buying 2 Notebooks and then 3 Pens gives revenue $10.00, 2 sales, 5 units, average sale $5.00, average quantity 2.5, Notebook stock 4, Pen stock 7, and reversed history `[3.0, 7.0]`.
- Selling 3 Hoodies gives one low-stock product, at least one sold-out product, and not all products sold at least once; revenue is $25 below the goal.
- Four and five one-Hoodie sales (restocking between sales as needed) produce revenues of $100 and $125, respectively: at goal with $0 distance, and above goal with $25 distance.

## Reflection questions

### Why is `saleCount` different from `saleTotals.length`?

`saleTotals.length` is the fixed capacity of the array (20). `saleCount` is the number of successful sales currently stored. The valid history is only the prefix from index 0 up to, but not including, `saleCount`; unused zero values do not represent sales. This distinction also lets the report work correctly before any sales and prevents it from including unused entries in averages or minimums.

### Why does rotating product references preserve each product's data?

The array stores references to `Product` objects. Rotation moves those references between array positions without changing or recreating the objects. Each product keeps its own name, price, stock, and `totalSold`; only its position (and therefore featured status) changes.

### Why does assigning to an enhanced-for loop variable not update `saleTotals`?

For a primitive array such as `double[]`, an enhanced-for loop variable receives a copy of each element's value. Assigning a new number to that local variable changes only the copy, not the array. To update an element, use an indexed assignment such as `saleTotals[i] = newValue`. (With a `Product[]`, the loop variable is a copied reference; changing the referenced object's fields affects that object, but assigning a different reference to the loop variable does not replace the array slot.)

## Extras

### Existing presentation extras

- Animated text and divider formatting in the console.
- A starting customer wallet of $100.

### Optional extensions after the required work

- Implement selection sort on a copied `Product[]`, leaving the inventory order unchanged.
- Add an undo-last-sale feature while keeping product stock, units sold, and sale history consistent.
- Add more display formatting or additional products, while preserving the required starting inventory for assignment tests.

Extras do not replace the required array algorithms, reports, tests, or other core assignment requirements.
