import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter First Mark: ");
        double mark_1 = input.nextDouble();
        System.out.print("Enter Scond Mark: ");
        double mark_2 = input.nextDouble();
        System.out.print("Enter Scond Mark: ");
        double mark_3 = input.nextDouble();

        while (mark_1 != 0 || mark_2 != 0 || mark_3 != 0) {
            double average = (mark_1 + mark_2 + mark_3) / 3;
            System.out.println("Yor average is: " + average);
        }
    }

}