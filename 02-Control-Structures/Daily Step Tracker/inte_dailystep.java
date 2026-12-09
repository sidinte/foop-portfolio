import java.util.Scanner;

public class inte_dailystep {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        int numberDays = input.nextInt();
        
        final int goal = 10000;
        int goalDays = 0;
        int total = 0;
        for (int day = 1; day <= numberDays; day++) {
            int steps = input.nextInt();
            System.out.println("Day " + day + ": " + steps + " steps");
            total += steps;
            if (steps >= goal) {
                goalDays++;
        }
    }
        double average = (double) total / numberDays;
        System.out.printf("Total Steps: %d %n", total);
        System.out.printf("Average Steps: %.2f %n", average);
        System.out.printf("Days Goal Reached: " + goalDays);
    }
}