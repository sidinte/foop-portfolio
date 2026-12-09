import java.util.Scanner;

public class inte_PE {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Exercise name: ");
        String name = input.nextLine();
        System.out.print("Number of Sets: ");
        int numSets = input.nextInt();
        System.out.print("Number of Reps per Set: ");
        int repsPerSet = input.nextInt();
        
        System.out.printf("Exercise: %s %n", name);
        for (int set = 1; set <= numSets; set++) {
            System.out.print("Set " + set + ":");
            for (int rep = 1; rep <= repsPerSet; rep++) {
                System.out.print(" " + rep);
            }
            System.out.println();
        }
        
        int totalReps = numSets * repsPerSet;
        System.out.printf("Total Reps: %d %n", totalReps);
    }
}