import java.util.Scanner;

public class CheckCharacter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a character: ");
        char ch = input.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("It is a capital letter.");
        } else {
            System.out.println("It is not a capital letter.");
        }

        input.close();
    }
}
