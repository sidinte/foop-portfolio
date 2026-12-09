import java.util.Scanner;

public class inte_lines {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Price of one meal: ");
        double onePrice = input.nextDouble();
        System.out.print("Quantity: ");
        int quantity = input.nextInt();
        System.out.print("Cash Given: ");
        double cashGiven = input.nextDouble();
        
        double total = onePrice * quantity;
        double change = cashGiven - total;
        
        System.out.printf("Total: P%.2f %n", total);
        System.out.printf("Cash: P%.2f %n", cashGiven);
        System.out.printf("Change: P%.2f %n", change);
    }
}