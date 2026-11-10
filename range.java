import java.util.Scanner;

public class range {
    public static void main(String[] args) {
        System.out.print("Enter a Number: ");

        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();

        if(num >= 40 || num <= 10) {
            System.out.println("Good");
        }
        else if(num >= 30 || num <= 20) {
            System.out.println("WoW");
        }
        else if (num < 30 && num > 20) {
            System.out.println("ok");
        }
    }
}
