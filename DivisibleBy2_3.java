import java.util.Scanner;

public class DivisibleBy2_3 {
    public static void main(String[] args) {
        Scanner nam = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = nam.nextInt();

        nam.close();
        
        if(num % 2 == 0 && num % 3 == 0) {
            System.out.println("The number " + num + " is divisible by both 2 and 3.");
        } else if(num % 2 == 0 || num % 3 == 0) {
            System.out.println("The number " + num + " is divisible by either 2 or 3.");
        } else if(num % 2 == 0 ^ num % 3 == 0) {
            System.out.println("The number " + num + " is divisible by either 2 or 3, but not both.");
        } else {
            System.out.println("The number " + num + " is not divisible by either 2 or 3.");
        }

    }
}
