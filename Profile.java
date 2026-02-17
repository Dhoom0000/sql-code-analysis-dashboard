package dashboard;

import java.io.IOException;

//Displays current user info:
public class Profile {
    public static void page() {
        CodeUtil.clearScreen();
        Session.displayLoggedInUserDetails();
        System.out.print("\nPress any key to go to the Navigation page...");
        waitForUserInput();

        Navigation.navbar();
        
    }

    private static void waitForUserInput() {
        try {
            System.in.read();
        } catch (IOException e) {
            System.out.println("Error while waiting for user input: " + e.getMessage());
        }
    }
}
