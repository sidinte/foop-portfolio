import java.util.Scanner;

public class inte_blanks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Weekly Allowance: ");
        double allowance = input.nextDouble();
        
        final int schoolDays = 5;
        
        double dailySpend = allowance / schoolDays;
        
        System.out.printf("Name: %s %n", name);
        System.out.printf("Weekly Allowance: P%.2f %n", allowance);
        System.out.printf("Daily Allowance: P%.2f %n", dailySpend);
    }
}
