package schoolstoresim;
import Store.Inventory;
import Store.Store;
import Window.EasierConsole;
import Window.PrettyConsole;


public class App {

    private static final String SAVE_FILE = "resources/inventory.json";

    private static Inventory inventory;
    private static Store store;
    private static double wallet;

    /**
     * Starts the school store simulator and displays the welcome message
     * and store inventory.
     *
     * @param args command-line arguments supplied to the application
     */
    public static void main(String[] args) {
        inventory = new Inventory();
        inventory.loadWallet(SAVE_FILE);
        wallet = inventory.getWallet();
        store = new Store(SAVE_FILE);

        EasierConsole.clearConsole();
        printWelcomeMessage();
        System.out.println(); // New Line

        while (true) {
            PrettyConsole.divider('=', 50);
            PrettyConsole.blinkText("Store Inventory:", 50, false);
            PrettyConsole.divider('=', 50);
            PrettyConsole.blinkText(store.toString(), 50, false);
            PrettyConsole.divider('=', 50);

            String input = getInput();
            if (input == null) {
                return;
            }
            wallet = store.addItem(input, wallet); // Assuming a wallet balance of $100 for demonstration
            inventory.setWallet(wallet);
            inventory.saveWallet(SAVE_FILE);
            EasierConsole.WaitForNextInput();
            EasierConsole.clearConsole();

        }
    }

    /**
     * Prints the welcome banner and a brief description of the simulator.
     */
    public static void printWelcomeMessage() {
        PrettyConsole.divider('=', 50, "Welcome to the School Store Simulator!");
        PrettyConsole.blinkText("This is a simple console application that simulates a school store.", 50, false);
        PrettyConsole.blinkText("You can view the store's inventory and purchase items.", 50, false);
        PrettyConsole.divider('=', 50);
    }

    public static void printGoodbyeMessage() {
        PrettyConsole.divider('=', 50, "Thank you for using the School Store Simulator!");
        PrettyConsole.blinkText("We hope you enjoyed your shopping experience.", 50, false);
        PrettyConsole.blinkText("Goodbye!", 50, false);
        PrettyConsole.divider('=', 50);
    }

    public static String getInput() {
        while (true) {
            PrettyConsole.divider('=', 50);
            System.out.println("");
            PrettyConsole.blinkText("Please enter your choice: ", 50, true);
            if (!EasierConsole.hasNextLine()) {
                printGoodbyeMessage();
                return null;
            }

            String input = EasierConsole.input();
            if (input.trim().isEmpty()) {
                PrettyConsole.blinkText("Invalid input. Please enter a valid choice.", 50, true);
                continue;
            }

            if (input.equalsIgnoreCase("exit")) {
                EasierConsole.clearConsole();
                printGoodbyeMessage();
                return null;
            }

            return input;
        }
    }
}