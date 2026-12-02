package Window;
import java.util.Scanner;

/**
 * Provides helper methods for reading user input and clearing the console.
 */
public class EasierConsole {

    /** Scanner shared by all input methods in this class. */
    static Scanner input = new Scanner(System.in);

    /**
     * Checks whether another line can be read from standard input.
     *
     * @return true if another line is available
     */
    public static boolean hasNextLine()
    {
        return input.hasNextLine();
    }

    /**
     * Reads the next line of input from standard input.
     *
     * @return the entered line
     */
    public static String input() 
    {
        return input.nextLine();
        
    }

    /**
     * Displays a prompt, then reads the next line of input.
     *
     * @param text the prompt to display
     * @return the entered line
     */
    public static String input(String text)
    {
        PrettyConsole.blinkText(text, 50, true);
        return input();
    }

    /**
     * Displays a prompt and repeatedly validates integer input.
     *
     * @param text the prompt to display
     * @return a valid integer
     */
    public static int inputInt(String text)
    {
        PrettyConsole.blinkText(text, 0, true);
        while (true) {
            try {
                return Integer.parseInt(input());
            } catch (NumberFormatException e) {
                PrettyConsole.blinkText("Invalid input. Please enter a valid integer: ", 0, true);
            }
        }
    }

    /**
     * Reads an integer and requires it to be within an inclusive range.
     *
     * @param text the prompt to display
     * @param minimum the smallest accepted value
     * @param maximum the largest accepted value
     * @return an integer within the requested range
     */
    public static int inputIntInRange(String text, int minimum, int maximum)
    {
        while (true) {
            int value = inputInt(text);
            if (value >= minimum && value <= maximum) return value;
            PrettyConsole.blinkText("Enter a number from " + minimum + " to " + maximum + ".", 0, false);
        }
    }

    /**
     * Displays a prompt and repeatedly validates decimal input.
     *
     * @param text the prompt to display
     * @return a valid double
     */
    public static double inputDouble(String text)
    {
        PrettyConsole.blinkText(text, 0, true);
        while (true) {
            try {
                return Double.parseDouble(input());
            } catch (NumberFormatException e) {
                PrettyConsole.blinkText("Invalid input. Please enter a valid number: ", 0, true);
            }
        }
    }

    /**
     * Reads a double and requires it to be within an inclusive range.
     *
     * @param text the prompt to display
     * @param minimum the smallest accepted value
     * @param maximum the largest accepted value
     * @return a double within the requested range
     */
    public static double inputDoubleInRange(String text, double minimum, double maximum)
    {
        while (true) {
            double value = inputDouble(text);
            if (value >= minimum && value <= maximum) return value;
            PrettyConsole.blinkText(String.format("Enter a number from %.2f to %.2f.", minimum, maximum));
        }
    }

    /**
     * Clears the console using the command appropriate for the operating system.
     * If clearing fails, it prints blank lines as a fallback.
     */
    public static void clearConsole() {
        try {
            String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            // Handle exception or fallback to printing newlines
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

}