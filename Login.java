package dashboard;

import java.util.Scanner;

public class Login {

    public static void login(UserData[] users, int attempt) {

        if (attempt < 4) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("\nPlease enter your e-mail address: ");
            String inputEmail = scanner.nextLine();
            System.out.println("Enter your password: ");
            String inputPassword = scanner.nextLine();

            // Check if the provided email and password match any user
            UserData currentUser = authenticateUser(users, inputEmail, inputPassword);

            if (currentUser != null) {
                CodeUtil.clearScreen();
                System.out.println("Login successful!\nWelcome, " + currentUser.getName());
                CodeUtil.delay(1000);

                //Saves logged-in user details for future use:
                Session.setLoggedInUser(currentUser);

            } else {
                System.out.println("Invalid email or password. Please try again.");
                login(users, attempt + 1); // Recursive call for another login attempt
            }

            

        } else {

            //If user has forgotten password:
            CodeUtil.clearScreen();
            System.out.println("Too many login attempts.\n");
            Scanner forgotPass = new Scanner(System.in);
            
            boolean isValid=false;

            char userChar = 0;

            while (!isValid) {
                System.out.println("Forgot Password?[y/n]:");
                String userInput = forgotPass.next();

                if (userInput.length() == 1) {
                    userChar = userInput.charAt(0);
                    if (userChar == 'y' || userChar == 'n' || userChar == 'Y' || userChar == 'N') {
                        isValid = true;
                        
                    } else {
                        System.out.println("Invalid input. Please enter 'y' or 'n'.");
                    }
                } else {
                    System.out.println("Please enter a single character.");
                }
                
                switch (userChar) {
                case 'y':
                case 'Y':
                    CodeUtil.clearScreen();
                    System.out.println("Please check your e-mail to reset your password.");
                    CodeUtil.delay(1000);
                    Launch.main(null);                    
                    break;
                case 'n':
                case 'N':
                    System.exit(0);
                default:
                    System.out.println("Error");
                    System.exit(0);
                    break;
            }
            
        }

        
    }
    }
    
    
    //compares user details:
    private static UserData authenticateUser(UserData[] users, String email, String password) {
        for (UserData user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                return user; // Return the authenticated user
            }
        }
        return null; // Return null if no matching user is found
    }
}
