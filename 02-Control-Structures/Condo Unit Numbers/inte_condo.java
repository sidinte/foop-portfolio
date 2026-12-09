import java.util.Scanner;

public class inte_condo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("First Floor: ");
        int first = input.nextInt();
        System.out.print("Last Floor: ");
        int last = input.nextInt();
        System.out.print("Number of units per floor: ");
        int numUnits = input.nextInt();
        
        int units = 0;
        for (int row = first; row <= last; row++) {
            if (row == 13) {
                continue;
            }
            System.out.print("Floor " + row + ":");
            for (int col = 1; col <= numUnits; col++) {
                System.out.print(" " + (row * 100 + col));
                units++;
            }
            System.out.println();
        }
        
        System.out.printf("Total Units: %d %n", units);
    }
}