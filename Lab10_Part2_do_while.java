import java.util.Scanner;

public class Lab10_Part2_do_while {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int n = input.nextInt();

        int i = 1;

        do {
            System.out.println("Employee #" + i);
            System.out.print("Enter age: ");
            int age = input.nextInt();

            System.out.print("Enter income: ");
            int income = input.nextInt();
            
            double tax = 0;
            double totalTax;

            if (age < 18) {
                tax = 0;
                System.out.println("No tax is applied.");
            } else {
                if (income < 10000) {
                    tax = 0.10;
                    totalTax = income * tax;
                    System.out.println("Tax for employee #" + i + ": $" + totalTax);
                } else if (income >= 10000 && income <= 50000) {
                    tax = 0.20;
                    totalTax = income * tax;
                    System.out.println("Tax for employee #" + i + ": $" + totalTax);
                } else if (income > 50000) {
                    tax = 0.30;
                    totalTax = income * tax;
                    System.out.println("Tax for employee #" + i + ": $" + totalTax);
                }
            }
            i++;
        } while (i <= n);
    }
}
