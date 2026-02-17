package dashboard;

public class CodeUtil {
    // Source: https://rootstack.com/en/blog/java-clear-screen
    // To clear the console screen:
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // Delay:
    public static void delay(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
