package controller;

import model.user;
import service.Authenticate;
import service.habitservice;
import service.journalservice;

import java.util.Scanner;

public class usercontroller {
    public static Scanner sc = new Scanner(System.in);
    private Authenticate auth = new Authenticate();
    private habitservice hab = new habitservice();
    private journalservice js = new journalservice();
    public void start() {
        System.out.println("Habbit Tracking App");
        while (true) {
            System.out.println("1.User login\n2.User Register");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    userlogin();
                    break;
                case 2:
                    userregister();
                    break;
                default:
                    System.out.println("Wrong choice");
                    break;
            }
        }
    }
    public void userlogin() {
        System.out.println("Please enter your username");
        String username = sc.next();
        System.out.println("Please enter your password");
        String password = sc.next();
        boolean sucess = auth.login(username,password);
        if (sucess) {
            System.out.println("Login successful");
            showuser(username);
        }
        else{
            System.out.println("Login failed");
        }

    }
    public void userregister() {
        System.out.println("Please enter your username");
        String username = sc.next();
        System.out.println("Please enter your password");
        String password = sc.next();
        boolean sucess = auth.register(username,password);
        if (sucess) {
            System.out.println("Register successful");
        }
        else{
            System.out.println("Register failed");
        }
    }
    private void showuser(String username) {
        while (true) {
            System.out.println("\nWelcome " + username);
            System.out.println("1. Add habit");
            System.out.println("2. View Habits");
            System.out.println("3. Mark habit Complete");
            System.out.println("4. Analytics");
            System.out.println("5. Journal");
            System.out.println("6. Update Password");
            System.out.println("7. Logout");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter habit name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter frequency: ");
                    String freq = sc.nextLine();

                    hab.addHabit(username, name, freq);
                    break;

                case 2:
                    hab.viewHabits(username);
                    break;

                case 3:
                    hab.viewHabits(username);
                    System.out.print("Enter habit number: ");
                    int index = sc.nextInt() - 1;

                    hab.markComplete(username, index);
                    break;
                case 4:
                    hab.showAnalytics(username);
                    hab.getTotalPoints(username);
                    break;
                case 5:
                    journalmenu(username);
                    break;
                case 6:
                    update(username);
                    break;

                case 7:
                    System.out.println("Logged out!");
                    return;

                default:
                    System.out.println("Wrong choice");
            }
        }
    }
    public void update(String username) {
        System.out.println("Please enter your email");
        String email = sc.next();
        System.out.println("Please enter your password");
        String password = sc.next();
        System.out.println("Enter your updated Emailid");
        String emailid = sc.next();
        System.out.println("Enter your updated Passwordid");
        String passwordid = sc.next();
       user u = auth.map.get(username);
       u.setPassword(passwordid);
       System.out.println("Your profile has been updated");
       return;
    }
    private void journalmenu(String username) {
        while (true) {
            System.out.println("\n📓 Journal Menu");
            System.out.println("1. Add Entry");
            System.out.println("2. View Entries");
            System.out.println("3. Back");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Write your note: ");
                    String note = sc.nextLine();

                    System.out.print("Enter mood (Happy/Sad/Neutral): ");
                    String mood = sc.nextLine();

                    js.addEntry(username, note, mood);
                    break;

                case 2:
                    js.viewEntries(username);
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

}
