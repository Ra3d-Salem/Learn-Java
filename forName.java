import java.util.Scanner;

public class forName {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name = input.nextLine();

        for (int i = 0; i < 5; i++) {
            System.out.println(name);
        }
    }
}
