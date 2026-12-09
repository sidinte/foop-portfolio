import java.util.Scanner;

public class inte_samalday {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Group Size: ");
        int groupSize = input.nextInt();
        System.out.print("Total Travel Time: ");
        int travelTime = input.nextInt();
        System.out.print("Budget per Person: ");
        int budgetPerson = input.nextInt();
        
        double boat = 30.00;
        double beachFee = 150.00;
        double cottageFee = 1500.00;

        double boatFee = (boat * 2)  * groupSize;
        double entranceFee = beachFee * groupSize;
        double totalCost = boatFee + entranceFee + cottageFee;
        double costPer = totalCost / groupSize;
        double cottageFare = cottageFee;
        int travelHours = travelTime / 60;
        int travelMinutes = travelTime % 60;
        boolean withinBudget = budgetPerson >= costPer;
        
        System.out.printf("Day Trip to \"Island Garden City of Samal\" %n");
        System.out.printf("Leader: %s %n", name);
        System.out.printf("Group Size: %d %n", groupSize);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatFee);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entranceFee);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottageFare);
        System.out.printf("%-14s%12.2f%n", "Total", totalCost);
        System.out.printf("%-14s%12.2f%n", "Per Person", costPer);
        System.out.printf("Travel Time: %d hr %d min %n", travelHours, travelMinutes);
        System.out.printf("Within Budget: %b %n", withinBudget);
    }
}