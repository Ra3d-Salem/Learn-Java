
import java.util.Scanner;

public class atm {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int userPIN = 2008;        // Set the correct PIN for the user
            double balance = 1000;     // Set the initial balance for the user
            int attempts = 0;          // Initialize the number of login attempts
            boolean loggedIn = false;  // Flag to track if the user is logged in
            boolean running;           // Flag to track if the ATM is running

            // Loop to allow the user to attempt login up to 4 times
            // If the user enters the correct PIN, they will be logged in and the loop will exit
            while (attempts < 4 && !loggedIn) {

                System.out.println("");
                System.out.print("Enter Your PIN: ");
                int inputPIN = input.nextInt();

                if (inputPIN == userPIN) {
                    System.out.println("");
                    System.out.println("*********************************");
                    System.out.println("* Login Successful!             *");
                    System.out.println("*********************************");

                    loggedIn = true;
                } else if (inputPIN != userPIN) {

                    if (attempts < 3) {

                        System.out.println("");
                        System.out.println("*********************************");
                        System.out.println("* Error in login....            *");
                        System.out.println("* Please try again..            *");
                        System.out.println("*********************************");

                    }
                    attempts++;
                }
            }

            // Check if the account is locked after 4 failed attempts
            // If the user has failed to log in after 4 attempts, display a message indicating that the account is locked
            if (attempts >= 4 && !loggedIn) {

                System.out.println("");
                System.out.println("*********************************");
                System.out.println("* Your account has been Locked! *");
                System.out.println("* Please try later..            *");
                System.out.println("*********************************");
            }

            running = loggedIn;
            while (running == true) {
                System.out.println("");
                System.out.println("*********************************");
                System.out.println("*             Menu              *");
                System.out.println("*********************************");
                System.out.println("* 1. Check balance              *");
                System.out.println("* 2. Deposit                    *");
                System.out.println("* 3. Withdraw                   *");
                System.out.println("* 4. Change PIN                 *");
                System.out.println("* 5. Exit                       *");
                System.out.println("*********************************");
                System.out.println("");

                System.out.print("Choose an option: ");
                int choice = input.nextInt();

                switch (choice) {
                    case 1:
                        boolean running_case1 = true;

                        while (running_case1 == true) {

                            System.out.println("");
                            System.out.println("*********************************");
                            System.out.println("* Your balance is: " + balance + "   JOD *");
                            System.out.println("*********************************");
                            
                            System.out.println("");
                            System.out.println("1. Back to Menu");
                            System.out.println("2. Exit");
                            System.out.print("Chose: ");
                            
                            int menu_case1 = input.nextInt();
                            
                            switch (menu_case1) {
                                case 1:
                                    running_case1 = false;
                                    
                                    break;
                            
                                case 2:
                                    running_case1 = false;
                                    running = false;
                                    break;
                            }
                        }

                        
                        break;
                    
                    case 2:
                        boolean running_case2 = true;
                        boolean again_case2 = false;
                        while (again_case2 == true || running_case2 == true) {
                            System.out.println("");
                            System.out.print("Enter Amount: ");
                            double deposit = input.nextDouble();

                            if (deposit > 0.0) {
                                balance = balance + deposit;

                                System.out.println("");
                                System.out.println("Deposit successful! ");
                                System.out.println("New balance is: " + balance + " JOD");

                                System.out.println("");
                                System.out.println("1. Back to Menu");
                                System.out.println("2. Exit");
                                System.out.print("Chose: ");

                                int menu_case2 = input.nextInt();

                                switch (menu_case2) {
                                    case 1:
                                        again_case2 = false;
                                        running_case2 = false;
                                        
                                        break;
                                
                                    case 2:
                                        again_case2 = false;
                                        running_case2 = false;
                                        running = false;

                                        break;
                                }
                                
                            } else {
                                System.out.println("");
                                System.out.println("Invalid amount!");
                                
                                System.out.println("");
                                System.out.println("1. Try again");
                                System.out.println("2. Back to Menu");
                                System.out.println("3. Exit");
                                System.out.print("Chose: ");

                                int again_or_menu = input.nextInt();

                                switch (again_or_menu) {
                                    case 1:
                                        running_case2 = false;
                                        again_case2 = true;
                                        
                                        break;
                                
                                    case 2:
                                        running_case2 = false;
                                        again_case2 = false;

                                        break;
                                    case 3:
                                        running_case2 = false;
                                        again_case2 = false;
                                        running = false;
                                }
                            }
                        }


                        break;
                    
                    case 3:
                        boolean running_case3 = true;
                        boolean again_case3 = false;
                        while (running_case3 == true || again_case3 == true) {
                            System.out.println("");
                            System.out.print("Enter amount: ");
                            int withdraw = input.nextInt();

                            if (withdraw > balance) {
                                System.out.println("");
                                System.out.println("Insufficent balance!");

                                again_case3 = true;

                            } else if (withdraw % 5 != 0) {
                                System.out.println("");
                                System.out.println("Amount must be a multiple of 5");

                                again_case3 = true;

                            } else if (withdraw > 500) {
                                System.out.println("");
                                System.out.println("Maximum withdrawal is 500 JOD");

                                again_case3 = true;

                            } else if (withdraw < 0) {
                                System.out.println("");
                                System.out.println("Amount must be greater than 0");

                                again_case3 = true;

                            } else {
                                balance = balance - withdraw;

                                System.out.println("");
                                System.out.println("Withdrawal successful! ");
                                System.out.println("New balance is: " + balance + " JOD");

                                again_case3 = false;
                            }
                        }

                        break;

                    case 4:
                        System.out.println("");
                        System.out.print("Enter your old PIN: ");
                        int oldPIN = input.nextInt();

                        System.out.println("");
                        System.out.print("Enter your new PIN: ");
                        int newPIN = input.nextInt();

                        System.out.println("");
                        System.out.print("Confirm new PIN: ");
                        int confirmPIN = input.nextInt();

                        if (oldPIN != userPIN) {
                            System.out.println("");
                            System.out.println("Wrong old PIN!");
                        } else if (newPIN == oldPIN) {
                            System.out.println("");
                            System.out.println("New PIN is same old PIN!");
                        } else if (newPIN != confirmPIN) {
                            System.out.println("");
                            System.out.println("PINs do not match!");
                        } else {
                            System.out.println("");
                            System.out.println("PIN changed successfully");
                        }

                        break;

                    case 5:
                        System.out.println("");
                        System.out.println("Thank you for using our ATM :)");

                        running = false;
                        break;

                    default:
                        System.out.println("");
                        System.out.println("Invalid option. Please try again.");

                        break;
                }
            }
        }
    }
}
