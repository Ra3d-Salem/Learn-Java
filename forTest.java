import java.util.Scanner;

public class forTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();

        for (int i = 1; i <= n && n < 100; i++) {
            System.out.println(i);
        }
    }
}