import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the Temperature: ");

        int temp = input.nextInt();

        System.out.print("Is the whether raining?");
        boolean raining = input.nextBoolean();

        if (temp > 25 && !raining) {
            System.out.println("It's a great day for outdoor sports!");
        } else {
            System.out.println("Stay indoors or find an indoor activity.");
        }
    }
}
