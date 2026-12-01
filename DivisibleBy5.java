import java.util.Scanner;

public class DivisibleBy5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");

        int num = input.nextInt();

        if (num % 5 == 0) {
            System.out.println("This number: " + num + " is Divisible By 5");            
        } else {
            System.out.println("This number: " + num +" is not divisible by 5");
        }
    }
}
