import java.util.Scanner;

public class atm {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int userPIN = 2008;
        double balance = 1000;
        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < 5 && !loggedIn) {
            
            System.out.println("****************");
            System.out.println("Enter Your PIN: ");
            int inputPIN = input.nextInt();

            if (inputPIN == userPIN) {
                System.out.println("*****************");
                System.out.println("Login Successful!");
                System.out.println("*****************");

                loggedIn = true;
            }
            else if (inputPIN != userPIN) {

                System.out.println("******************");
                System.out.println("Error in login....");
                System.out.println("******************");
                System.out.println("Please try again..");
                System.out.println("******************");

                attempts ++;
            }
        }
        
        if (attempts >= 5 && !loggedIn) {

            System.out.println("*****************************");
            System.out.println("Your account has been Locked!");
            System.out.println("*****************************");
            System.out.println("Please try later..");
            System.out.println("******************");

        } else {
            System.out.println("******************");
            System.out.println("Error in login....");
            System.out.println("******************");
            System.out.println("Please try again..");
            System.out.println("******************");
        }

    }    
}
