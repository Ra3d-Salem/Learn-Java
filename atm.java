
import java.util.Scanner;

public class atm {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int userPIN = 2008;
            double balance = 1000;
            int attempts = 0;
            boolean loggedIn = false;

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

            while (loggedIn) {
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

                    default:
                        break;
                }
            }
        }
    }
}
