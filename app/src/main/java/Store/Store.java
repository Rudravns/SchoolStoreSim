package Store;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import JDecode.dictionary;
import Window.PrettyConsole;

public class Store {
    ///  Time in milliseconds between each letter
    private final int blinkTime = 10;
    //               NAME   PRICE
    private final HashMap<String, Double> storeInventory = new HashMap<>();
    private final ArrayList<String> CartList = new ArrayList<>();

    // Constructor
    public Store() {
        setupInventory();
    }

    public Store(String filePath) {
        Object inventoryValue = JsonDataFile.read(filePath).get("StoreInventory");
        if (!(inventoryValue instanceof dictionary)) {
            throw new IllegalArgumentException("Expected a 'StoreInventory' object in " + filePath);
        }

        HashMap<String, Object> inventoryData = ((dictionary) inventoryValue).toHashMap();
        if (inventoryData.isEmpty()) {
            throw new IllegalArgumentException("Expected at least one store item in " + filePath);
        }
        for (Map.Entry<String, Object> entry : inventoryData.entrySet()) {
            if (entry.getKey().trim().isEmpty() || !(entry.getValue() instanceof Number)) {
                throw new IllegalArgumentException("Store item names and prices must be valid in " + filePath);
            }
            double price = ((Number) entry.getValue()).doubleValue();
            if (!Double.isFinite(price) || price < 0) {
                throw new IllegalArgumentException("Store item prices must be non-negative finite numbers in " + filePath);
            }
            storeInventory.put(entry.getKey(), price);
        }
    }


    // Main Functions
    private void setupInventory() {
        addStockItem("Water", 1.5);
        addStockItem("Granola Bar", 2.0);
        addStockItem("Notebook", 3.5);
        addStockItem("Pen", 1.0);
        addStockItem("Hoodie", 25.0);
        addStockItem("Sticker", 0.75);
    }

    private void addStockItem(String name, double price) {
        storeInventory.put(name, price);
    }
    
    /** Purchases an item from the store if the customer has sufficient funds. 
     * @param name the name of the item to add
     * @param wallet the amount of money the customer has
     * @param quantity the quantity of the item to purchase
     *  
     * @return true if the purchase was successful, false otherwise
     * @see {@link #addItem(String, double)} for 1 item purchases.
     * 
    **/
    public double addItem(String name, double wallet, int quantity) {
        if (quantity <= 0) {
            PrettyConsole.blinkText("Quantity must be greater than zero.", blinkTime);
            return wallet;
        }
        String itemName = findItemName(name);
        if (itemName == null) {
            PrettyConsole.blinkText("Item not found in inventory.", blinkTime);
            return wallet;
        }
        return addItem(itemName, storeInventory.get(itemName) * quantity, wallet);
    }

    /** Purchases an item from the store if the customer has sufficient funds. 
     * @param name the name of the item to add
     * @param wallet the amount of money the customer has
     * Assumed to be purchasing 1 item
     * 
     * @return wallet after purchase if successful, or the original wallet amount if unsuccessful
     * 
     * @see {@link #addItem(String, double, int)} for more than 1 item purchases.
    **/
    public double addItem(String name, double wallet) {
        String itemName = findItemName(name);
        if (itemName == null) {
            PrettyConsole.blinkText("Item not found in inventory.", blinkTime);
            return wallet;
        }
        return addItem(itemName, storeInventory.get(itemName), wallet);
    }

    /** Private Overloader for addItem to handle the actual purchase logic and avoid code repetition.
     * @param name the name of the item to add
     * @param price the price of the item to add
     * @param wallet the amount of money the customer has
     * 
     * @return wallet after purchase if successful, or the original wallet amount if unsuccessful
     */
    private double addItem(String name, double price, double wallet) {
        if (wallet >= price) {
            wallet -= price;
            PrettyConsole.blinkText("Purchase successful! Remaining balance: $" + wallet, blinkTime);
            return wallet;
        } else {
            PrettyConsole.blinkText("Insufficient funds. You need $" + (price - wallet) + " more to purchase " + name, blinkTime);
        }
        return wallet;
    }

    private String findItemName(String name) {
        if (name == null) {
            return null;
        }
        for (String itemName : storeInventory.keySet()) {
            if (itemName.equalsIgnoreCase(name.trim())) {
                return itemName;
            }
        }
        return null;
    }


    // Getters
    public double getPrice(String name) {
        String itemName = findItemName(name);
        return itemName == null ? -1 : storeInventory.get(itemName);
    }

    public HashMap<String, Double> getInventory() {
        return storeInventory;
    }



    // Print Functions
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (String name : storeInventory.keySet()) {
            sb.append(i).append(". ").append(name).append(": $").append(storeInventory.get(name)).append("\n");
            i++;
        }
        return sb.toString();
    }
}