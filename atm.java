
import java.util.Scanner;

public class atm {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int userPIN = 2008;
            double balance = 1000;
            int attempts = 0;
            boolean loggedIn = false;
            boolean running;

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

            if (attempts >= 4 && !loggedIn) {

                System.out.println("");
                System.out.println("*********************************");
                System.out.println("* Your account has been Locked! *");
                System.out.println("* Please try later..            *");
                System.out.println("*********************************");
            }

            running = loggedIn;

            while (running) {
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
                        System.out.println("");
                        System.out.println("*********************************");
                        System.out.println("* Your balance is: " + balance + "   JOD *");
                        System.out.println("*********************************");

                        
                        break;
                    
                    case 2:
                        while (again) {
                            
                        }
                        System.out.println("");
                        System.out.print("Enter Amount: ");
                        double deposit = input.nextDouble();

                        if (deposit > 0.0) {
                            balance = balance + deposit;

                            System.out.println("");
                            System.out.println("Deposit successful! ");
                            System.out.println("New balance is: " + balance + " JOD");
                        } else {
                            System.out.println("");
                            System.out.println("Invalid amount!");
                        }

                        break;

                    case 3:
                        System.out.println("");
                        System.out.print("Enter amount: ");
                        int withdraw = input.nextInt();

                        if (withdraw > balance) {
                            System.out.println("");
                            System.out.println("Insufficent balance!");
                        } else if (withdraw % 5 != 0) {
                            System.out.println("");
                            System.out.println("Amount must be a multiple of 5");
                        } else if (withdraw > 500) {
                            System.out.println("");
                            System.out.println("Maximum withdrawal is 500 JOD");
                        } else if (withdraw < 0) {
                            System.out.println("");
                            System.out.println("Amount must be greater than 0");
                        } else {
                            balance = balance - withdraw;
                            System.out.println("");
                            System.out.println("Withdrawal successful! ");
                            System.out.println("New balance is: " + balance + " JOD");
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
