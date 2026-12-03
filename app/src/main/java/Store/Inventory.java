package Store;

import java.util.HashMap;

import JDecode.dictionary;
import JDecode.saver;
import Window.PrettyConsole;


public class Inventory {
    private final int blinkTime = 10; // Time in milliseconds between each letter
    private HashMap<String, Integer> items; // Key: Item name, Value: Quantity
    private double wallet = 0.0;

    public Inventory(double wallet) {
        this.wallet = wallet;
        items = new HashMap<>();
    }

    public Inventory() {
        items = new HashMap<>();
    }

    public void addItem(String itemName, int quantity, boolean purchased) {
        PrettyConsole.divider('=', 50);
        
        PrettyConsole.blinkText("Confirming purchase...", blinkTime);
        if (purchased) {
            PrettyConsole.blinkText("Purchase confirmed. Adding " + itemName + " to inventory.", blinkTime);
            items.put(itemName, items.getOrDefault(itemName, 0) + quantity);
        } else {
            PrettyConsole.blinkText("Cannot confirm purchase. Please try again", blinkTime);
        }

        PrettyConsole.divider('=', 50);
    }

    /**
     * Adds an item to the inventory with the specified name and quantity.
     *
     * @param itemName the name of the item to add
     * @param quantity the quantity of the item to add  
     */
    public void addItem(String itemName, int quantity) {
        PrettyConsole.divider('=', 50);
        PrettyConsole.blinkText("Confirming purchase...", blinkTime);
        PrettyConsole.blinkText("Cannot confirm purchase. Please try again", blinkTime);
        PrettyConsole.divider('=', 50);
    }

    public void removeItem(String itemName, int quantity) {
        if (items.containsKey(itemName)) {
            int currentQuantity = items.get(itemName);
            if (currentQuantity <= quantity) {
                items.remove(itemName);
            } else {
                items.put(itemName, currentQuantity - quantity);
            }   
        }
    }

    public int getItemQuantity(String itemName) {
        return items.getOrDefault(itemName, 0);
    }



    public void setWallet(double wallet) {
        this.wallet = wallet;
    }
    
    // Getters
    public double getWallet() {
        return wallet;
    }

    public void loadWallet(String filePath) {
        dictionary data = JsonDataFile.read(filePath);
        Object userValue = data.get("user");
        if (!(userValue instanceof dictionary)) {
            throw new IllegalArgumentException("Expected a 'user' object in " + filePath);
        }

        Object walletValue = ((dictionary) userValue).get("wallet");
        if (!(walletValue instanceof Number)) {
            throw new IllegalArgumentException("Expected a numeric 'user.wallet' in " + filePath);
        }

        double loadedWallet = ((Number) walletValue).doubleValue();
        if (!Double.isFinite(loadedWallet) || loadedWallet < 0) {
            throw new IllegalArgumentException("Expected 'user.wallet' to be a non-negative finite number in " + filePath);
        }
        wallet = loadedWallet;
    }

    public void saveWallet(String filePath) {
        dictionary data = JsonDataFile.read(filePath);
        Object userValue = data.get("user");
        if (!(userValue instanceof dictionary)) {
            throw new IllegalArgumentException("Expected a 'user' object in " + filePath);
        }

        ((dictionary) userValue).add("wallet", wallet);
        saver.Save(filePath, data, 4);
    }
    
    public HashMap<String, Integer> getAllItems() {
        return new HashMap<>(items);
    }
}