import java.util.Scanner;

public class inte_orgshirtorder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Number of shirts: ");
        int shirts = input.nextInt();
        input.nextLine();
        System.out.print("Buyer's Name: ");
        String name = input.nextLine();
        System.out.print("Shirt size: ");
        char shirtSize = input.next().charAt(0);
        System.out.print("Amount paid: ");
        double amountPaid = input.nextDouble();
        
        final double shirtPrice = 285.00;
        final int shirtPacks = 5;
        
        double totalCost = (shirtPrice * shirts);
        int packs = shirts / shirtPacks; 
        int looseShirts = shirts % shirtPacks;
        double balance = totalCost - amountPaid;
        double paid = amountPaid;
        int percentPaid = (int) (amountPaid / totalCost * 100);
        boolean fullyPaid = amountPaid >= totalCost;
        
        
        System.out.printf("Buyer: %s %n", name);
        System.out.printf("Size: %c %n", shirtSize);
        System.out.printf("Shirts: %d %n", shirts);
        System.out.printf("Packs of 5: %d %n", packs);
        System.out.printf("Loose Shirts: %d %n", looseShirts);
        System.out.printf("Total Cost: P%.2f %n", totalCost);
        System.out.printf("Amount Paid: P%.2f %n", paid);
        System.out.printf("Balance: P%.2f %n", balance);
        System.out.printf("Percent Paid: %d%% %n", percentPaid);
        System.out.printf("Fully Paid: %b %n", fullyPaid);
    }
}