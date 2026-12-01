package Store;
import java.util.HashMap;

public class Store {
    //               NAME   PRICE
    private HashMap<String, Double> storeInventory = new HashMap<>();

    // Constructor
    public Store() {
        setupInventory();
    }



    // Main Functions
    private void setupInventory() {
        addItem("Water", 1.5);
        addItem("Granola Bar", 2.0);
        addItem("Notebook", 3.5);
        addItem("Pen", 1.0);
        addItem("Hoodie", 25.0);
        addItem("Sticker", 0.75);
    }
    
    /** Purchases an item from the store if the customer has sufficient funds. 
     * @param name the name of the item to add
     * @param wallet the amount of money the customer has
     * @param quantity the quantity of the item to purchase
     *  
     * @return true if the purchase was successful, false otherwise
     * 
    **/
    public double purchaseItem(String name, double wallet, int quantity) {
        if (storeInventory.containsKey(name)) {
            double price = storeInventory.get(name) * quantity;
            if (wallet >= price) {
                wallet -= price;
                System.out.println("Purchase successful! Remaining balance: $" + wallet);
                return wallet;
            } else {
                System.out.println("Insufficient funds. You need $" + (price - wallet) + " more to purchase " + name);
            }
        } else {
            System.out.println("Item not found in inventory."); 
        }
        return wallet;
    }

    /** Purchases an item from the store if the customer has sufficient funds. 
     * @param name the name of the item to add
     * @param wallet the amount of money the customer has
     * Assumed to be purchasing 1 item
     * 
     * @return wallet after purchase if successful, or the original wallet amount if unsuccessful
     * 
     * @deprecated Use {@link #purchaseItem(String, double, int)} instead for more than 1 item purchases.
    **/
    public double purchaseItem(String name, double wallet) {
        if (storeInventory.containsKey(name)) {
            double price = storeInventory.get(name);
            
            if (wallet >= price) {
                wallet -= price;
                System.out.println("Purchase successful! Remaining balance: $" + wallet);
            } else {
                System.out.println("Insufficient funds. You need $" + (price - wallet) + " more to purchase " + name);
            }
        } else {
            System.out.println("Item not found in inventory."); 
        }
        return wallet;
    }



    /**
     * Adds an item to the store's inventory with the specified name and price.
     *
     * @param name the name of the item to add
     * @param price the price of the item to add
     * 
     * 
     * @return void
     */
    private void addItem(String name, double price) {
        storeInventory.put(name, price);
    }

    private void removeItem(String name) {
        storeInventory.remove(name);
    }



    // Getters
    public double getPrice(String name) {
        if (!storeInventory.containsKey(name)) {return -1;}
        return storeInventory.get(name);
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