import java.util.Scanner;

public class number {
    public static void main(String[] args) {
        System.out.println("Enter a Number: ");
        
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();

        if(num % 2 == 0) {
            System.out.println("This is even Number");
        }
        else {
            System.out.println("This is odd Number");
        }


        scan.close();
    }
}