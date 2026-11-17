import java.util.Scanner;

public class quiz {
    public static void main(String[] args) {
        System.out.print("Enter a number: ");

        Scanner s = new Scanner(System.in);

        int num1 = s.nextInt();
        System.out.print("Enter a number: ");
        int num2 = s.nextInt();
        System.out.print("Enter a number: ");
        int num3 = s.nextInt();

        if (num1 > num2 && num1 > num3) {
            System.out.println("Number: " + num1 + " is the biggist");
        } 
        else if (num2 > num1 && num2 > num3) {
            System.out.println("Number: " + num2 + " is the biggist");
        }
        else if (num3 > num1 && num3 > num2) {
            System.out.println("Number: " + num3 + " is the biggist");
        }
        s.close();
    }    
}
