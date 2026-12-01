package Store;

import java.util.HashMap;

import Window.PrettyConsole;

public class Inventory {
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
        
        PrettyConsole.blinkText("Confirming purchase...");
        if (purchased) {
            System.out.println("Purchase confirmed. Adding " + itemName + " to inventory.");
            items.put(itemName, items.getOrDefault(itemName, 0) + quantity);
        } else {
            System.out.println("Cannot confirm purchase. Please try again");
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
        PrettyConsole.blinkText("Confirming purchase...");
        PrettyConsole.blinkText("Cannot confirm purchase. Please try again");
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
    
    public HashMap<String, Integer> getAllItems() {
        return new HashMap<>(items);
    }
}