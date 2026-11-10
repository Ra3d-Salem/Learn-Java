import java.util.Scanner;

public class FeverCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the child's temperature: ");
        double temp = input.nextDouble();

        if (temp <= 36 || temp >= 40) {
            System.out.println("Go to hospital ");
            
        } 
        else if (temp >= 36.1 || temp <= 37.2) {
            System.out.println("No fever ");
        }

        input.close();
    }
}