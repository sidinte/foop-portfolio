import java.util.Scanner;

public class inte_fine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Book Type: ");
        char type = input.next().charAt(0);
        System.out.print("Days Overdue: ");
        int overdue = input.nextInt();
        
        double ratePerDay;
        if (type == 'R') {
            ratePerDay = 20.00;
        } else if (type == 'F') {
            ratePerDay = 10.00;
        } else {
            ratePerDay = 5.00;
        }
        
        double totalFine = overdue * ratePerDay;
        
        String borrowing;
        if (totalFine >= 100) {
            borrowing = ("Suspended");
        } else {
            borrowing = ("Allowed");
        }
        
        System.out.printf("Borrower: %s %n", name);
        System.out.printf("Days Overdue: %d %n", overdue);
        System.out.printf("Fine: P%.2f %n", totalFine);
        System.out.printf("Borrowing: %s %n", borrowing);
    }
}