import java.util.Scanner;

public class inte_savings {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Item Name: ");
    String itemName = input.nextLine();
    System.out.print("Price: ");
    double price = input.nextDouble();
    System.out.print("Amount saved each week: ");
    double amountSaved = input.nextDouble();
    
    double totalSaved = 0;
    int weeksNeeded = 0;
    
    for (int week = 1; totalSaved < price; week++) {
        totalSaved += amountSaved;
        System.out.printf("Week %d: P%.2f %n", week, totalSaved);
        weeksNeeded = week;
    }
    
    double extraMoney = totalSaved - price;
    System.out.printf("Item: %s %n", itemName);
    System.out.println("Weeks Needed: " + weeksNeeded);
    System.out.printf("Extra Money: P%.2f %n", extraMoney);
    }
}