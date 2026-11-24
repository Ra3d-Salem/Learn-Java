import java.util.Scanner;
public class dvd {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Enter the number of DVDs: ");

        int numDVDs = input.nextInt();
        System.out.println("************************");
        
        input.close();
        
        int DVDprice = 3;
        int totalCost = numDVDs * DVDprice;

        double discount, discountedTotal;

        switch (totalCost) {
            case 20:
                discount = 0.02;
                discountedTotal = totalCost - (totalCost * discount);

                System.out.println("You have received a 2% discount.");
                System.out.println("************************");
                break;
            case 30:
                discount = 0.03;
                discountedTotal = totalCost - (totalCost * discount);

                System.out.println("You have received a 3% discount.");
                System.out.println("************************");
                break;
            case 40:
                discount = 0.04;
                discountedTotal = totalCost - (totalCost * discount);

                System.out.println("You have received a 4% discount.");
                System.out.println("************************");
                break;
            default:
                discount = 0.0;
                discountedTotal = totalCost - (totalCost * discount);

                System.out.println("No discount applied.");
                System.out.println("************************");
        }

        System.out.println("The total cost for " + numDVDs + " DVDs is: " + totalCost);
        System.out.println("************************");
        System.out.println("Your discount is: " + discount);
        System.out.println("************************");
        System.out.println("The discounted total is: " + discountedTotal);
        System.out.println("************************");
    }
}