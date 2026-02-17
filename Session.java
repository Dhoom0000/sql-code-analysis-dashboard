package dashboard;

public class Session {

    //Saves and displays logged-in user's data when needed:
    private static UserData loggedInUser;

    public static void setLoggedInUser(UserData user) {
        loggedInUser = user;
    }

    public static UserData getLoggedInUser() {
        return loggedInUser;
    }

    public static void displayLoggedInUserDetails() {
        UserData user = getLoggedInUser();

        if (user != null) {
            System.out.println("Logged-In User Details:");
            System.out.println("=========================");
            System.out.println("ID: " + user.getID());
            System.out.println("Name: " + user.getName());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Status: " + user.getStatus());
            System.out.println("=========================");
        } else {
            System.out.println("No user is currently logged in.");
        }
    }
}
