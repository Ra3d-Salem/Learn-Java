import java.util.Scanner;

public class Lab4_Part2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Student's Grade (from 0-100): ");
        int grade = input.nextInt();

        if (grade > 100 || grade < 0) {
            System.out.println("Error.....");
        } else if (grade >= 90) {
            System.out.println("Your Grade is A");
            if (grade >= 95 && grade <= 100) {
                System.out.println("Honor student: Certificate awarded");
            }
        } else if (grade >= 80 && grade < 90) {
            System.out.println("Your Grade is B");
        } else if (grade >= 70 && grade < 80) {
            System.out.println("Your Grade is C");
        } else if (grade >= 60 && grade < 70) {
            System.out.println("Your Grade is D");
        } else if (grade < 60) {
            System.out.println("Your Grade is F");
        }

    }
}
