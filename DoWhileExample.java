import java.util.Scanner;

public class DoWhileExample {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int try_time = 5;
        int num = 1;
        int space = 6;

        System.out.print("Enter Your Name: ");
        String name = input.nextLine();
        System.out.println("");
        System.out.println("*******************");
        do {
            System.out.println("* " + num + ". " + name + " *");
            try_time --;
            num ++;
        } while (try_time > 0);
        System.out.println("*******************");
    }
}
