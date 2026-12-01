package Window;
import java.util.List;

/**
 * Provides formatted console output helpers.
 */
public class PrettyConsole {
    /**
     * Prints text one character at a time.
     *
     * @param text the text to print
     * @param wait milliseconds to wait between characters
     * @param notNextLine whether to omit the final newline
     */
    public static void blinkText(String text, long wait, boolean notNextLine) {
        for (char letter : text.toCharArray()) {
            System.out.print(letter);

            try {
                Thread.sleep(wait);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        if (!notNextLine) {
            System.out.println();
        }
    }

    /**
     * Prints text one character at a time and adds a newline afterward.
     *
     * @param text the text to print
     * @param wait milliseconds to wait between characters
     */
    public static void blinkText(String text, long wait) {
        blinkText(text, wait, false);
    }

    /**
     * Prints text at the default character speed and adds a newline afterward.
     *
     * @param text the text to print
     */
    public static void blinkText(String text) {
        blinkText(text, 50, false);
    }

    /**
     * Prints a numbered list or a message when the list is empty.
     *
     * @param array the items to print
     * @param <T> the item type
     */
    public static <T> void show_array(List<T> array) {
        if (array.isEmpty()) {
            System.out.println("No students have been added yet.");
            return;
        }

        int i = 1;
        for (T item : array) {
            System.out.println(i + ". " + item);
            i++;
        }
    }

    /**
     * Prints a divider made from a repeated character.
     *
     * @param letter the character used for the divider
     * @param times the number of times to print the character
     */
    public static void divider(char letter, int times){
        for (int i = 0; i<times; i++){
            System.out.print(letter);
        }
        System.out.println();
    }

    /**
     * Prints a divider, a centered title, and another divider.
     *
     * @param letter the character used for the divider
     * @param times the width of each divider
     * @param text the title to print
     */
    public static void divider(char letter, int times, String text){

        divider(letter, times);
        int padding = Math.max(0, (times - text.length()) / 2);
        System.out.printf("%" + (padding + text.length()) + "s%n", text);
        divider(letter, times);
    }
   
    /**
    * Pauses the program until the user presses Enter.
     */
    public static void pause() {
        System.out.println();
        EasierConsole.input("Press Enter to continue...");
    }

}