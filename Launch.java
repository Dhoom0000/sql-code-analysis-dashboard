/*
Name: Dhrumil Shah
SID: ******
Group: M.A.R.D.D

Module: Software Principles (2022 MOD003484 TRI2 F01CAM)
Assignment: 011
*/

package dashboard;

import java.io.File;
import java.io.IOException;

public class Launch {

    private static final String FILE_SEPARATOR = File.separator;

    //Main Method:
    public static void main(String[] args) {

        CodeUtil.clearScreen();

        // Intro:
        System.out.println("Welcome To The SQL Code Dashboard\nCreated by Dhrumil Shah.\n");
        System.out.println();

        CodeUtil.delay(1000);

        CodeUtil.clearScreen();

        System.out.println("Loading...\n");
        FileCreator.go();

        CodeUtil.clearScreen();

        String path = null;

        try {
            path = new File(".").getCanonicalPath();
        } catch (IOException e) {
            System.out.println("Error: while getting the path of the program.");
        }

        UserData userData = new UserData("", "", "", "", "");

        userData.load(path + FILE_SEPARATOR + "dashboard" + FILE_SEPARATOR + "files"+ FILE_SEPARATOR + "users.csv");

        CodeUtil.clearScreen();

        //Redirect to login:

        Login.login(userData.getUsers(),1);

        UserData loggedInUser = Session.getLoggedInUser();

        //Access homepage after successfully logging in:

        Home.page();    

    }
}
