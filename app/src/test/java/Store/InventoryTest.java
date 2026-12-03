package Store;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class InventoryTest {

    @Test
    void loadsAndSavesWalletWithoutReplacingStoreInventory() throws IOException {
        Path outputDirectory = Path.of("build", "test-output");
        Files.createDirectories(outputDirectory);
        Path inventoryFile = outputDirectory.resolve("inventory.json");
        Files.writeString(inventoryFile, "{\n"
                + "  \"user\": {\"name\": \"John Doe\", \"wallet\": 100.0},\n"
                + "  \"StoreInventory\": {\"Water\": 1.5, \"Notebook\": 3.5}\n"
                + "}");

        Inventory inventory = new Inventory();
        inventory.loadWallet(inventoryFile.toString());
        assertEquals(100.0, inventory.getWallet(), 0.0);

        inventory.setWallet(12.5);
        inventory.saveWallet(inventoryFile.toString());

        Inventory reloadedInventory = new Inventory();
        reloadedInventory.loadWallet(inventoryFile.toString());
        assertEquals(12.5, reloadedInventory.getWallet(), 0.0);
        assertTrue(Files.readString(inventoryFile).contains("\"StoreInventory\""));
        assertEquals(1.5, new Store(inventoryFile.toString()).getPrice("water"), 0.0);
    }
}
