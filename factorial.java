import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Factorial Number: ");
        int num = input.nextInt();
        int total = 1;

        for (int i = 1; i <= num; i++) {
            total = total * i;
        }
        System.out.println("The Total factorial for: !" + num + " is: " + total);
    }
}
