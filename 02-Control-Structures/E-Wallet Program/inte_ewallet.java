import java.util.Scanner;

public class inte_ewallet {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0;
        double balance = input.nextDouble();
        
        
        do {
            choice = input.nextInt();
            switch (choice) {
                case 1: 
                    double cash = input.nextDouble();
                    balance += cash;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f %n", cash, balance);
                    break;
                case 2: 
                    double pay = input.nextDouble();
                    if (pay <= balance) {
                        balance -= pay;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f %n", pay, balance);
                    } else {
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                case 3: 
                    System.out.printf("Balance: P%.2f %n", balance);
                    break;
                case 4: 
                    break;
                default: 
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        
        System.out.println("Thank you!");
        System.out.printf("Final Balance: P%.2f %n", balance);
    }
}